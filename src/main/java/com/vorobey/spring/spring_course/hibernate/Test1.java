package com.vorobey.spring.spring_course.hibernate;

import com.vorobey.spring.spring_course.hibernate.entity.Employee;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;


public class Test1 {
    public static final String GREEN = "\u001B[38;5;46m";
    public static final String RED = "\u001B[31m";

    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()) {

            Session session = factory.getCurrentSession();
            Employee emp = new Employee("Michail", "Pobeditel", "Sales", 10000);
            session.beginTransaction();
            session.persist(emp);

            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        }
    }
}


