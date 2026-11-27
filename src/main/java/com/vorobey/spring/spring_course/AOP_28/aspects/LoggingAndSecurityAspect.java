package com.vorobey.spring.spring_course.AOP_28.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAndSecurityAspect {

    @Before("execution(* get*())")
    public void beforeGetLoggingBookAdvice() {
        System.out.println("beforeGetBookAdvice: попытка получить книгу/журнал");
    }

    @Before("execution(* get*())")
    public void beforeGetSecurityBookAdvice() {
        System.out.println("beforeGetSecurityBookAdvice: проверка прав пользователя на получение");
    }
}
