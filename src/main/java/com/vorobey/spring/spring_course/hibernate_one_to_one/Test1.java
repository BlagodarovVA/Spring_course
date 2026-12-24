package com.vorobey.spring.spring_course.hibernate_one_to_one;

import com.vorobey.spring.spring_course.hibernate_one_to_one.entity.Detail;
import com.vorobey.spring.spring_course.hibernate_one_to_one.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Objects;


public class Test1 {
    public static final String GREEN = "\u001B[38;5;46m";
    public static final String RED = "\u001B[31m";
    public static final String PURPLE = "\u001b[38;5;135m";

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .addAnnotatedClass(Detail.class)
                .buildSessionFactory();
        Session session = null;

        try{

            session = factory.getCurrentSession();
            // 1
//            Employee employee = new Employee("Vorobey", "Obichniy", "IT", 700);
//            Detail detail = new Detail("Minsk", "12345", "test@email");
            // 2
//            Employee employee = new Employee("Oleg", "Smirnov", "Security", 800);
//            Detail detail = new Detail("Baku", "54321", "osmirnov@email");
//
//            employee.setEmpDetail(detail);

            session.beginTransaction();
//            session.persist(employee);          // save
            // 3
//            Employee emp = session.find(Employee.class, 1);
//            System.out.println(PURPLE +  emp);
//            System.out.println(PURPLE +  emp.getEmpDetail());


            Employee emp = session.find(Employee.class, 2);
            session.remove(emp);
            System.out.println(PURPLE +  emp);
            System.out.println(PURPLE +  emp.getEmpDetail());


            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        } finally {
            Objects.requireNonNull(session).close();
            factory.close();
        }
    }
}


