package com.vorobey.spring.spring_course.AOP;

import org.springframework.stereotype.Component;

@Component
public class UniLibrary extends AbstractLibrary{

    public void getBook(Book book) {
        System.out.println("-> Мы берём книгу из UniLibrary: " + '\'' + book.getName() +'\'');
    }

    public void returnBook() {
        System.out.println("<- Мы возвращаем книгу в UniLibrary");
    }

    public void getMagazine() {
        System.out.println("-> Мы берём журнал из UniLibrary");
    }

    public String returnMagazine() {
        System.out.println("<- Мы возвращаем журнал в UniLibrary");
        return "OK";
    }
}
