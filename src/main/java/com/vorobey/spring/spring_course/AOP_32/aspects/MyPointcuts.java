package com.vorobey.spring.spring_course.AOP_32.aspects;


import org.aspectj.lang.annotation.Pointcut;

public class MyPointcuts {

    @Pointcut("execution(* abc*(..))")
    public void allAddMethods(){};

}
