package senla.internship;

import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ConfigurationBuilder;

import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class IoCContainer {
    private static final Map<Class<?>, Object> container = new HashMap<>();
    private static Reflections reflections;
    private static Properties props = new Properties();

    static {
        try {
            InputStream in = IoCContainer.class.getResourceAsStream("/application.properties");
            Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8);
            props.load(reader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        reflections = new Reflections(
                new ConfigurationBuilder()
                        .forPackage("senla.internship")
                        .setScanners(Scanners.TypesAnnotated, Scanners.SubTypes)
        );

        Set<Class<?>> beans = reflections.getTypesAnnotatedWith(Component.class);
        for (Class<?> bean : beans) {
            Object beanInstance = resolveDependencies(bean);
            container.put(bean, beanInstance);
        }
    }

    public static Object getBean(Class<?> clazz) {
        Object bean = findInContainer(clazz);
        if (bean == null) {
            throw new NoSuchElementException("Бин не найден: " + clazz.getName());
        }
        return bean;
    }

    // Разрешаем зависимости у компонента(должен быть 1 конструктор)
    private static Object resolveDependencies(Class<?> bean) {
        List<Constructor<?>> constructors = Arrays.stream(bean.getDeclaredConstructors()).toList();
        if (constructors.size() == 1) {
            Constructor<?> constructor = constructors.getFirst();
            constructor.setAccessible(true);
            Object instance;
            if (constructor.isAnnotationPresent(Autowire.class)) {
                List<Class<?>> types = Arrays.stream(constructor.getParameterTypes()).toList();
                List<Object> dependencies = new ArrayList<>();
                for (Class<?> type : types) {
                    dependencies.add(findDependency(type));
                }
                try {
                    instance = constructor.newInstance(dependencies.toArray());
                }
                catch (InstantiationException | InvocationTargetException | IllegalArgumentException |
                       IllegalAccessException ex) {
                    throw new RuntimeException(ex.getMessage());
                }
            }
            else {
                try {
                    instance = constructor.newInstance();
                }
                catch (InstantiationException | InvocationTargetException | IllegalArgumentException |
                       IllegalAccessException ex) {
                    throw new RuntimeException(ex.getMessage());
                }
            }

            resolveValues(bean, instance);
            fieldInjection(bean, instance);
            setterInjection(bean, instance);

            return instance;
        }
        else {
            throw new IllegalStateException("Класс " + bean.getName() + " содержит больше 1 конструктора.");
        }
    }

    // Сначала ищем переданную зависимость в контейнере, затем ищем ей имплементацию,
    // если был передан интерфейс/абстрактный класс
    // и затем рекурсивно разрешаем зависимости уже для неё.
    private static Object findDependency(Class<?> type) {
        Object existing = findInContainer(type);
        if (existing != null) {
            return existing;
        }

        if (type.isInterface() || Modifier.isAbstract(type.getModifiers())) {
            Class<?> implementation = reflections.getSubTypesOf(type).stream()
                    .filter(c -> c.isAnnotationPresent(Component.class))
                    .filter(c -> !c.isInterface() && !Modifier.isAbstract(c.getModifiers()))
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException(
                            "Нет @Component-реализации для " + type.getName()));

            return findDependency(implementation);
        }

        return resolveDependencies(type);
    }

    // Поиск в контейнере классов переданного типа или имплементаций
    private static Object findInContainer(Class<?> type) {
        Object direct = container.get(type);
        if (direct != null) {
            return direct;
        }
        return container.entrySet().stream()
                .filter(e -> type.isAssignableFrom(e.getKey()))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }

    // Заполнение @Value
    private static void resolveValues(Class<?> bean, Object beanInstance) {
        List<Field> fields = Arrays.stream(bean.getDeclaredFields()).toList();
        for (Field field : fields) {
            if (field.isAnnotationPresent(Value.class)) {
                String propertyName = field.getAnnotation(Value.class).value();
                String propertyValue = props.getProperty(propertyName);
                field.setAccessible(true);
                try {
                    field.set(beanInstance, propertyValue);
                } catch (IllegalAccessException ex) {
                    throw new RuntimeException(ex.getMessage());
                }
            }
        }
    }

    // Инъекция через поле
    private static void fieldInjection(Class<?> bean, Object instance) {
        List<Field> fields = Arrays.stream(bean.getDeclaredFields()).toList();
        for (Field field : fields) {
            if (field.isAnnotationPresent(Autowire.class)) {
                Class<?> dependencyClass = field.getType();
                Object dependency = findDependency(dependencyClass);
                field.setAccessible(true);
                try {
                    field.set(instance, dependency);
                } catch (IllegalAccessException ex) {
                    throw new RuntimeException(ex.getMessage());
                }
            }
        }
    }

    // Инъекция через сеттер
    private static void setterInjection(Class<?> bean, Object instance) {
        List<Method> methods = Arrays.stream(bean.getDeclaredMethods()).toList();
        for (Method method : methods) {
            if (method.isAnnotationPresent(Autowire.class) && method.getParameterCount() == 1) {
                Class<?> dependencyClass = method.getParameterTypes()[0];
                Object dependency = findDependency(dependencyClass);
                method.setAccessible(true);
                try {
                    method.invoke(instance, dependency);
                } catch (InvocationTargetException | IllegalAccessException ex) {
                    throw new RuntimeException(ex.getMessage());
                }
            }
        }
    }
}