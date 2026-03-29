package com.dcj.JobApp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // These are the thing that we need to pass to the 'execution' and how we pass them as an expression
    // Return_type Full_class_name.Method_name(Arguments)
    // * represent for 'all'
    @Before("execution(* com.dcj.JobApp.service.JpaJobService.*(..) )")
    // JointPoint is uses to join the relevant method with the aspect
    public void logMethodCall(JoinPoint jp) {
        LOGGER.info("Method called " + jp.getSignature().getName());
    }

    @After("execution(* com.dcj.JobApp.service.JpaJobService.getAllJobs(..) ) || execution(* com.dcj.JobApp.service.JpaJobService.getJob(..) )")
    // JointPoint is uses to join the relevant method with the aspect
    public void logMethodExecuted(JoinPoint jp) {
        LOGGER.info("Method executed " + jp.getSignature().getName());
    }
}
