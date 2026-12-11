package com.vorobey.spring.spring_course.hibernate;

import com.vorobey.spring.spring_course.hibernate.entity.Employee;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;


public class Test1 {
    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()) {

            Session session = factory.getCurrentSession();
            Employee emp = new Employee("Valery", "Blagodarov", "IT", 5000);
            session.beginTransaction();
            session.persist(emp);

            session.getTransaction().commit();
        }
    }
}

