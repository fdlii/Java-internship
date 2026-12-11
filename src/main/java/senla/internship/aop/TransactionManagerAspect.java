package senla.internship.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionManagerAspect {

    @Pointcut("@annotation(senla.internship.aop.Transaction)")
    public void transactionalMethods() {}

    @Before("transactionalMethods()")
    public void beforeCall(JoinPoint jp) {

    }

    @AfterReturning(pointcut = "transactionalMethods()")
    public void afterReturn(JoinPoint jp) {

    }

    @AfterThrowing(pointcut = "transactionalMethods()")
    public void afterError(JoinPoint jp) {

    }
}
