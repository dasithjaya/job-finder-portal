package com.dcj.JobApp.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);

    @Around("execution(* com.dcj.JobApp.service.JpaJobService.getJob(..)) && args(postId)")
    // Here we can pass the other arguments after JoinPoint
    public Object validateAndUpdateApiRequestParams(ProceedingJoinPoint pjp, int postId) throws Throwable {
        // There the argument can be updated
        if(postId < 0){
            LOGGER.info("Issue in argument for " + pjp.getSignature().getName());
            postId = -postId;
        }
        // If we call proceed() without arguments, then it will not use the updated arguments
        // Because of that, we need to pass the updated argument
        Object obj = pjp.proceed(new Object[]{postId});

        return obj;
    }
}
