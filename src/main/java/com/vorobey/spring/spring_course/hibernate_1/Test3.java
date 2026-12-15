package com.vorobey.spring.spring_course.hibernate_1;

import com.vorobey.spring.spring_course.hibernate_1.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;


public class Test3 {
    public static final String GREEN = "\u001B[38;5;46m";
    public static final String RED = "\u001B[31m";
    public static final String PURPLE = "\u001b[38;5;135m";

    public static void main(String[] args) {

        // try with resources - ресурсы освобождаются автоматически
        try (SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()) {

            Session session = factory.getCurrentSession();
            session.beginTransaction();

            // отбор строк из БД запросом HQL
//            List<Employee> emps = session.createQuery("from Employee").getResultList();

//            List<Employee> emps = session
//                    .createQuery("from Employee where name = 'Yan'", Employee.class)
//                    .getResultList();

            List<Employee> emps = session
                    .createQuery("from Employee where salary > 2000", Employee.class)
                    .getResultList();



            for (Object e: emps) {
                System.out.println(PURPLE + e);
            }


            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        }
    }
}


