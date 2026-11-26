package com.vorobey.spring.spring_course.AOP.aspects;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(public void get*(*))")     // 1 параметр любого типа
    @Before("execution(public void get*(..))")       // любое кол-во параметров любого типа
    public void beforeGetBookAdvice() {
        System.out.println("beforeGetBookAdvice: попытка получить книгу");
    }

    @Before("execution(public * return*())")
    public void beforeReturnAdvice() {
        System.out.println("beforeReturnAdvice: попытка вернуть книгу или журнал");
    }

    @After("execution(public void com.vorobey.spring.spring_course.AOP.UniLibrary.getBook())")
    public void afterGetBookAdvice() {
        System.out.println("afterGetBookAdvice: после получения книги");
    }
}
