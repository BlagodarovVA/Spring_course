package com.vorobey.spring.spring_course.hibernate_one_to_one;

import com.vorobey.spring.spring_course.hibernate_one_to_one.entity.Detail;
import com.vorobey.spring.spring_course.hibernate_one_to_one.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Objects;


public class Test2 {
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
            // 2
//            Employee employee = new Employee("Nikolay", "Ivanov", "HR", 850);
//            Detail detail = new Detail("New York", "87658732", "nik@email");
//
//            employee.setEmpDetail(detail);
//            detail.setEmployee(employee);
//            session.beginTransaction();
//
//            session.persist(detail);

/*
            System.out.println(PURPLE +  emp);
            System.out.println(PURPLE +  emp.getEmpDetail());
*/
            // 3
//            session.beginTransaction();
//            Detail detail = session.find(Detail.class, 4);
//            System.out.println(detail.getEmployee());

            // 4
//            session.beginTransaction();
//            Detail detail = session.find(Detail.class, 1);
//            session.remove(detail);                       // удаление не сработает

            // 5
            session.beginTransaction();
            Detail detail = session.find(Detail.class, 1);
            detail.getEmployee().setEmpDetail(null);        // разрушаем связь между записями
            session.remove(detail);                         // удаление сработает





            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        } finally {
            Objects.requireNonNull(session).close();
            factory.close();
        }
    }
}


