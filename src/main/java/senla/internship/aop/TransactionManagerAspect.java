package senla.internship.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import senla.internship.dao.ConnectionHolder;

@Aspect
@Component
public class TransactionManagerAspect {
    private final ConnectionHolder connectionHolder;

    private static final ThreadLocal<Integer> DEPTH = ThreadLocal.withInitial(() -> 0);

    @Autowired
    public TransactionManagerAspect(ConnectionHolder connectionHolder) {
        this.connectionHolder = connectionHolder;
    }

    @Pointcut("@annotation(senla.internship.aop.Transaction)")
    public void transactionalMethods() {}

    @Around("transactionalMethods()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        boolean owner = DEPTH.get() == 0;
        DEPTH.set(DEPTH.get() + 1);
        try {
            if (owner) connectionHolder.beginTransaction();

            Object result = pjp.proceed();

            if (owner) connectionHolder.endTransaction(true);
            return result;
        } catch (Throwable t) {
            if (owner) connectionHolder.endTransaction(false);
            throw t;
        } finally {
            DEPTH.set(DEPTH.get() - 1);
        }
    }
}