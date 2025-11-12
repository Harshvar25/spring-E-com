package com.sahara.SpringEcom.Aop;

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

    @Around("execution(* com.sahara.SpringEcom.Service.ProductService.getProdById(..)) && args(id)")
    public Object validateAndUpdate(ProceedingJoinPoint joinPoint, Integer id) throws Throwable {

        if(id < 0){
            LOGGER.info("ProdId is negative, updating it");
            id = -id;
        }

        Object obj = joinPoint.proceed(new Object[]{id});

        return obj;
    }
}
