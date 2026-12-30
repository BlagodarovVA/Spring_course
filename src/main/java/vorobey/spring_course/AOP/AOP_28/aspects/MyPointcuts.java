package vorobey.spring_course.AOP.AOP_28.aspects;


import org.aspectj.lang.annotation.Pointcut;

public class MyPointcuts {

    @Pointcut("execution(* add*(..))")
    public void allAddMethods(){};

}
