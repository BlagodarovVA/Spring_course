package vorobey.spring_course.AOP.AOP_28.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Order(10)
public class SecurityAspect {

    @Before("vorobey.spring_course.AOP.AOP_28.aspects.MyPointcuts.allAddMethods()")
    public void beforeAddSecurityBookAdvice() {
        System.out.println("...beforeAddSecurityBookAdvice: проверка прав пользователя на получение");
        System.out.println("-------------------------------");
    }
}
