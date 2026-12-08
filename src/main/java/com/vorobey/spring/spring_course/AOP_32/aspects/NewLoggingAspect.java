package com.vorobey.spring.spring_course.AOP_32.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class NewLoggingAspect {

    @Around("execution(public String returnBook())")
    public Object aroundReturnBookLoggingAdvice(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("aroundReturnBookLoggingAdvice: в библиотеку пытаются вернуть книгу");

        long  begin = System.currentTimeMillis();
        Object targetMethodResult = proceedingJoinPoint.proceed();
        targetMethodResult = "Преступление и наказание";
        long  end = System.currentTimeMillis();

        System.out.println("aroundReturnBookLoggingAdvice: в библиотеку вернули книгу");
        System.out.println("aroundReturnBookLoggingAdvice: время выполнения returnBook() = " + (end - begin) + " мс");
        return targetMethodResult;
    }
}



