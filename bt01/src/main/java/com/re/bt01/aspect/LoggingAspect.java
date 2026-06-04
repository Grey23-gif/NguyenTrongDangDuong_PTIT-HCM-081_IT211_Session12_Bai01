package com.re.bt01.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.re.bt01.controller.*.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        log.info("[BEFORE] Method called: {}", joinPoint.getSignature().getName());
        log.info("[BEFORE] Arguments: {}", Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.re.bt01.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        log.info("[AFTER RETURNING] Method: {}", joinPoint.getSignature().getName());
        log.info("[AFTER RETURNING] Result: {}", result);
    }

    @Around("execution(* com.re.bt01.controller.*.*(..))")
    public Object measureControllerExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info("[AROUND] Method {} executed in {} ms",
                joinPoint.getSignature().getName(),
                end - start
        );

        return result;
    }
}
