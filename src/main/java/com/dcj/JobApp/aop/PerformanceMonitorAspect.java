package com.dcj.JobApp.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitorAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceMonitorAspect.class);

    @Around("execution(* com.dcj.JobApp.service.JpaJobService.*(..) )")
    // If we use @Around type, we must use return type as Object
    // Because proceed() will return an object
    public Object monitorExecutionTime(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        // We must use proceed() method. Other wise this method will not execute
        Object obj = pjp.proceed();
        long end = System.currentTimeMillis();

        LOGGER.info("Time taken for " + pjp.getSignature().getName()  + " method - " + (end - start) + "ms");

        return  obj;
    }
}
