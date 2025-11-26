package com.adigitallab.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceAspect {

    @Around("@annotation(com.adigitallab.aop.TrackTime)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed(); // call the real business method

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        System.out.println(
                joinPoint.getSignature() + " executed in " + executionTime + " ms"
        );
        return result;
    }
}
