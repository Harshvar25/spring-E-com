package com.sahara.SpringEcom.Aop;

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
    //    when you want something to be around from the begininig to the end
    //    use case is how much time it takes to complete a method
    // joinPoint.proceed() returns an Object that's why return type is Object
    @Around("execution(* com.sahara.SpringEcom.Service.ProductService.getProducts(..))")
    public Object montiorTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object obj = joinPoint.proceed();

        long end = System.currentTimeMillis();

        LOGGER.info("Time taken by : " + joinPoint.getSignature().getName() + " is " + (end-start) + " ms");

        return obj;
    }
}
