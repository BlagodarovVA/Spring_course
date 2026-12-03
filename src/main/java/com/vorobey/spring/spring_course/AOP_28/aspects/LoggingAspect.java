package com.vorobey.spring.spring_course.AOP_28.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Order(-10)
public class LoggingAspect {

    @Before("MyPointcuts.allGetMethods()")
    public void beforeGetLoggingBookAdvice() {
        System.out.println("...beforeGetLoggingBookAdvice: логирование попытки получить книгу/журнал");
    }

//    @Pointcut("execution(* com.vorobey.spring.spring_course.AOP_28.UniLibrary.*(..))")
//    private void allMethodsFromUniLibrary(){};
//
//    @Pointcut("execution(public void com.vorobey.spring.spring_course.AOP_28.UniLibrary.returnMagazine())")
//    private void returnMagazineFromUniLibrary(){};
//
//    @Pointcut("allMethodsFromUniLibrary() && !returnMagazineFromUniLibrary()")
//    private void allMethodsExceptReturnMagazineFromUniLibrary(){};
//
//
//    @Before("allMethodsExceptReturnMagazineFromUniLibrary()")
//    public void beforeAllMethodsExceptReturnMagazineAdvice() {
//        System.out.println("beforeAllMethodsExceptReturnMagazineAdvice: Log #10");
//    }


//    @Pointcut("execution(* com.vorobey.spring.spring_course.AOP_28.UniLibrary.get*())")
//    private void allGetMethodsFromUniLibrary(){};
//
//    @Pointcut("execution(* com.vorobey.spring.spring_course.AOP_28.UniLibrary.return*())")
//    private void allReturnMethodsFromUniLibrary(){};
//
//    @Pointcut("allGetMethodsFromUniLibrary() || allReturnMethodsFromUniLibrary()")
//    private void allGetAndReturnMethodsFromUniLibrary(){}
//
//
//    @Before("allGetMethodsFromUniLibrary()")
//    public void beforeGetLoggingAdvice(){
//        System.out.println("beforeGetLoggingAdvice: writing log #1");
//    }
//
//    @Before("allReturnMethodsFromUniLibrary()")
//    public void beforeReturnLoggingAdvice(){
//        System.out.println("beforeReturnLoggingAdvice: writing log #2");
//    }
//
//    @Before("allGetAndReturnMethodsFromUniLibrary()")
//    public void beforeGetAndReturnLoggingAdvice(){
//        System.out.println("beforeGetAndReturnLoggingAdvice: writing log #3");
//    }


}
