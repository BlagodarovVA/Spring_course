package com.vorobey.spring.spring_course.hibernate_2;

import com.vorobey.spring.spring_course.hibernate_1.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Test1 {
    public static final String GREEN = "\u001B[38;5;46m";
    public static final String RED = "\u001B[31m";

    public static void main(String[] args) {
        // try with resources - ресурсы освобождаются автоматически
        try (SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()) {

            Session session = factory.getCurrentSession();
//            Employee emp = new Employee("Кандрат", "Кондратьев", "Литература", 2200);
//            session.beginTransaction();
//            session.persist(emp);           // сохранение в БД

            session.getTransaction().commit();

            System.out.println(GREEN + "Done!");
        }
    }
}


