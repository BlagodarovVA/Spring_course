package com.vorobey.spring.spring_course.hibernate_1;

import com.vorobey.spring.spring_course.hibernate_1.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Test4 {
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

//            Employee emp = session.find(Employee.class, 1);
//            emp.setSalary(7500);

            session.createQuery("update Employee set salary = 1000 where name = 'Кандрат'")
                    .executeUpdate();


            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        }
    }
}


