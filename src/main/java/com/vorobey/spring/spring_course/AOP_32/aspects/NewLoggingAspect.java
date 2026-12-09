package com.vorobey.spring.spring_course.AOP_32.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import static com.vorobey.spring.spring_course.AOP_32.Test3.RED;
import static com.vorobey.spring.spring_course.AOP_32.Test3.RESET;

@Component
@Aspect
public class NewLoggingAspect {

    @Around("execution(public String returnBook())")
    public Object aroundReturnBookLoggingAdvice(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("aroundReturnBookLoggingAdvice: в библиотеку пытаются вернуть книгу");

//        long  begin = System.currentTimeMillis();
        Object targetMethodResult = null;
        try {
            targetMethodResult = proceedingJoinPoint.proceed();
        } catch (Exception e) {
            System.out.println(RED + "aroundReturnBookLoggingAdvice: было поймано исключение " + e + RESET);
//            targetMethodResult = "Неизвестное название книги";
            throw e;    // пробрасываем исключение дальше, работа прекратиться, лог будет записан
        }
//        targetMethodResult = "Преступление и наказание";
//        long  end = System.currentTimeMillis();

        System.out.println("aroundReturnBookLoggingAdvice: в библиотеку вернули книгу");
//        System.out.println("aroundReturnBookLoggingAdvice: время выполнения returnBook() = " + (end - begin) + " мс");
        return targetMethodResult;
    }
}



