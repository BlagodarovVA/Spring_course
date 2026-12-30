package vorobey.spring_course.AOP.AOP_32.aspects;

import vorobey.spring_course.AOP.AOP_28.Book;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Order(-10)
public class LoggingAspect {

    @Before("vorobey.spring_course.AOP.AOP_32.aspects.MyPointcuts.allAddMethods()")
    public void beforeAddLoggingBookAdvice(JoinPoint joinPoint) {

        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        System.out.println("methodSignature = " + methodSignature);
        System.out.println("methodSignature.getMethod() = " + methodSignature.getMethod());
        System.out.println("methodSignature.getReturnType() = " + methodSignature.getReturnType());
        System.out.println("methodSignature.getName() = " + methodSignature.getName());

        if (methodSignature.getName().equals("addBook")) {
            Object[] arguments = joinPoint.getArgs();
            for (Object obj:arguments) {
                if (obj instanceof Book) {
                   Book myBook = (Book) obj;
                    System.out.println("О книге: название - " + myBook.getName() + ", автор - " + myBook.getAuthor()
                                    + ", год издания - " + myBook.getYearOfPublication());
                } else if (obj instanceof String ) {
                    System.out.println("Книгу в библиотеку добавляет " + obj);
                }
            }
        }

        System.out.println("...beforeAddLoggingBookAdvice: логирование попытки получить книгу/журнал");
        System.out.println("-------------------------------");
    }



}
