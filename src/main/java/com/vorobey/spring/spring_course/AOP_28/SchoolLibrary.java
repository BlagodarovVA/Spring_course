package com.vorobey.spring.spring_course.AOP_28;

import org.springframework.stereotype.Component;

@Component
public class SchoolLibrary extends AbstractLibrary{

    public void getBook() {
        System.out.println("-> Мы берём книгу из SchoolLibrary");
    }
}
