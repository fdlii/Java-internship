package senla.internship;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import senla.internship.config.BaseConfig;
import senla.internship.controller.AppUserController;
import senla.internship.controller.BookingController;
import senla.internship.controller.RoomController;
import senla.internship.controller.UserCredentialsController;
import senla.internship.dto.request.AppUserRequest;
import senla.internship.dto.request.CreateBookingRequest;
import senla.internship.dto.request.RoomRequest;
import senla.internship.dto.request.UserCredentialsRequest;
import senla.internship.entity.RoomType;

import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Application {
    private static final int THREADS = 10;

    private static final int ITERATIONS = 3;

    public static void main(String[] args) throws Exception {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {

            context.getEnvironment().setActiveProfiles("seed"); // активация профиля liquibase
            context.register(BaseConfig.class);
            context.refresh();

            long userId = createAppUser(context);
            long roomId = createRoom(context);

            BookingController bookingController = context.getBean(BookingController.class);

            System.out.printf("Тестовые данные: пользователь=%d, комната=%d%n", userId, roomId);
            System.out.printf("Запускаем %d потоков по %d бронирований%n", THREADS, ITERATIONS);

            runTasks(bookingController, userId, roomId);

            System.out.println("Броней в базе всего: " + bookingController.findAllBookings().size());
        }
    }

    private static long createAppUser(AnnotationConfigApplicationContext context) {
        long credentialsId = context.getBean(UserCredentialsController.class)
                .createUserCredentials(new UserCredentialsRequest("test_admin", "secret", "ADMIN"));

        return context.getBean(AppUserController.class)
                .createAppUser(new AppUserRequest(credentialsId, "Иван", "Иванович", "Тестов",
                        "test_admin@example.com", "+70000000001"));
    }

    private static long createRoom(AnnotationConfigApplicationContext context) {
        return context.getBean(RoomController.class)
                .createRoom(new RoomRequest(
                        "A-301",
                        "Переговорка «Альфа»",
                        (short) 3,
                        (short) 8,
                        (short) 15,
                        LocalTime.of(9, 0),
                        LocalTime.of(21, 0),
                        RoomType.FULL,
                        1200.0,
                        List.of("проектор", "маркерная доска")));
    }

    private static void runTasks(BookingController bookingController,
                                 long userId, long roomId) throws InterruptedException {
        AtomicInteger created = new AtomicInteger();
        AtomicInteger failed = new AtomicInteger();
        CountDownLatch startLine = new CountDownLatch(1);

        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        try {
            for (int i = 0; i < THREADS; i++) {
                executor.submit(() -> {
                    try {
                        startLine.await();   // все потоки начинают одновременно
                        for (int j = 0; j < ITERATIONS; j++) {
                            long bookingId = bookingController.createBooking(
                                    new CreateBookingRequest(userId, roomId, (short) 1, (short) 1));
                            bookingController.findBookingById(bookingId);
                            bookingController.findAllBookings();
                            created.incrementAndGet();
                        }
                    } catch (Exception e) {
                        failed.incrementAndGet();
                        Throwable cause = e.getCause() == null ? e : e.getCause();
                        System.err.printf("Поток %s: %s (причина: %s)%n",
                                Thread.currentThread().getName(),
                                e.getMessage(),
                                cause.getMessage());
                    }
                    return null;
                });
            }
            startLine.countDown();
            executor.shutdown();
            if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                executor.shutdownNow();
            }
        } finally {
            executor.shutdownNow();
        }

        System.out.printf("Успешно создано: %d, ошибок: %d%n", created.get(), failed.get());
        if (failed.get() > 0) {
            System.out.println("Для INSERT в booking в базе должны существовать строки "
                    + "app_user(" + userId + ") и room(" + roomId + ") — примени сид через профиль seed");
        }
    }
}