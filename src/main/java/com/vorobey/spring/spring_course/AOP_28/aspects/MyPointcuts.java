package com.vorobey.spring.spring_course.AOP_28.aspects;


import org.aspectj.lang.annotation.Pointcut;

public class MyPointcuts {

    @Pointcut("execution(* add*(..))")
    public void allAddMethods(){};

}
