package com.vorobey.spring.spring_course.AOP_32.aspects;

import com.vorobey.spring.spring_course.AOP_32.Student;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.vorobey.spring.spring_course.AOP_32.Test2.RED;
import static com.vorobey.spring.spring_course.AOP_32.Test2.RESET;

@Component
@Aspect
public class UniversityLoggingAspect {

//    @Before("execution(* getStudents())")
//    public void beforeGetStudentsLoggingAdvice(){
//        System.out.println("beforeGetStudentsLoggingAdvice: логируем получение" +
//                "списка студентов перед методом getStudents");
//    }


//    @AfterReturning(pointcut = "execution(* getStudents())", returning = "students")
//    public void afterReturningGetStudentsLoggingAdvice(List<Student> students){
//        Student firstStudent = students.getFirst();
//
//        String nameSurname = firstStudent.getNameSurname();
//        nameSurname = "Mr." + nameSurname;
//        firstStudent.setNameSurname(nameSurname);
//
//        double avgGrade = firstStudent.getAvgGrade();
//        avgGrade = avgGrade + 1;
//        firstStudent.setAvgGrade(avgGrade);
//
//
//        System.out.println("afterReturningGetStudentsLoggingAdvice: логируем получение" +
//                "списка студентов после метода getStudents");
//    }

//    @AfterThrowing(pointcut = "execution(* getStudents())", throwing = "custException")
//    public void afterThrowingGetStudentsLoggingAdvice(Throwable custException){
//        System.out.println("afterThrowingGetStudentsLoggingAdvice: логируем " +
//                "выброс исключения: " + RED + custException + RESET);
//    }

    @After("execution(* getStudents())")
    public void afterGetStudentsLoggingAdvice(){
        System.out.println("afterGetStudentsLoggingAdvice: логируем нормальное окончание работы метода" +
                " или выброс исключения");
    }


}




























