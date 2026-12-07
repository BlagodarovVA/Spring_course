package com.vorobey.spring.spring_course.AOP_32.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Order(10)
public class SecurityAspect {

    @Before("MyPointcuts.allAddMethods()")
    public void beforeAddSecurityBookAdvice() {
        System.out.println("...beforeAddSecurityBookAdvice: проверка прав пользователя на получение");
        System.out.println("-------------------------------");
    }
}
