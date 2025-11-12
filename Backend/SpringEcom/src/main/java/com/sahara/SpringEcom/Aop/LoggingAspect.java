package com.sahara.SpringEcom.Aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Aspect class responsible for logging method execution, often called a cross-cutting concern.
 * This class is marked as an @Component for Spring bean management and @Aspect to define AOP logic.
 */
@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // -------------------------------------------------------------------------
    // AOP Pointcut Expression Guide
    // -------------------------------------------------------------------------

    /*
     * Pointcut expressions use the 'execution' pattern:
     * execution(<return-type> <package.ClassName>.<methodName>(<arguments>))
     * * * Wildcards:
     * - The first '*' matches ANY return type.
     * - '..' matches zero or more arguments of any type.
     * - 'execution(* com.sahara.SpringEcom.Service.ProductService.*(..))'
     * would target ALL methods in the ProductService class.
     * * * Advice (@Before):
     * - @Before is the Advice; it executes *before* the target method.
     * - The string is the Pointcut; it defines *which* method is targeted.
     * * * Logical Operators:
     * - Multiple methods can be targeted by connecting expressions with '||' (OR).
     * Example: "execution(* methodA(..)) || execution(* methodB(..))"
     */

    /**
     * @Before advice targets ONLY the 'addOrUpdateProduct' function in ProductService.
     * We use JoinPoint to access metadata (like the method name) about the execution.
     */
    @Before("execution(* com.sahara.SpringEcom.Service.ProductService.addOrUpdateProduct(..))")
    public void logMethodCall(JoinPoint joinPoint){
        // logMethodCall is the Advice that runs before the target method.
        // joinPoint.getSignature().getName() retrieves the name of the method being executed.
        LOGGER.info("Method called " + joinPoint.getSignature().getName());
    }
    @After(
            "execution(* com.sahara.SpringEcom.Service.ProductService.getProducts(..)) || " +
                    "execution(* com.sahara.SpringEcom.Service.OrderService.getAllOrderResponses(..))"
    )
    public void logMethodExecuted(JoinPoint joinPoint){
        LOGGER.info("Method Executed: " + joinPoint.getSignature().getName());
    }

    @AfterThrowing(
            "execution(* com.sahara.SpringEcom.Service.ProductService.getProducts(..)) || " +
                    "execution(* com.sahara.SpringEcom.Service.OrderService.getAllOrderResponses(..))"
    )
    public void logMethodCrash(JoinPoint joinPoint){
        LOGGER.info("Method Crashed: " + joinPoint.getSignature().getName());
    }

    @AfterReturning(
            "execution(* com.sahara.SpringEcom.Service.ProductService.getProducts(..)) || " +
                    "execution(* com.sahara.SpringEcom.Service.OrderService.getAllOrderResponses(..))"
    )
    public void logMethodReturned(JoinPoint joinPoint){
        LOGGER.info("Method Returned Something Successfully: " + joinPoint.getSignature().getName());
    }


}