package vorobey.spring_course.hibernate.hibernate_one_to_many_uni;


import vorobey.spring_course.hibernate.hibernate_one_to_many_uni.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import vorobey.spring_course.hibernate.hibernate_one_to_many_uni.entity.Department;
import vorobey.spring_course.hibernate.hibernate_one_to_many_uni.entity.Employee;

import java.util.Objects;


public class Test1 {
    public static final String GREEN = "\u001B[38;5;46m";
    public static final String RED = "\u001B[31m";
    public static final String PURPLE = "\u001b[38;5;135m";
    public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .addAnnotatedClass(Department.class)
                .buildSessionFactory();
        Session session = null;

        try{
            session = factory.getCurrentSession();

            // 1
//            Department dep = new Department("HR", 500, 1300);
//            Employee emp1 = new Employee("Oleg", "Ivanov", 800);
//            Employee emp2 = new Employee("Tolik", "Prosto", 1000);
//
//            dep.addEmployeeToDepartment(emp1);
//            dep.addEmployeeToDepartment(emp2);
//
//            session.beginTransaction();
//
//            session.persist(dep);

            // 2
//            session.beginTransaction();
//
//            Department department = session.find(Department.class, 5);
//            System.out.println(PURPLE + department);
//            System.out.println(department.getEmps());

//            Employee employee = session.find(Employee.class, 10);
//            System.out.println(RESET + employee);
//            System.out.println(employee.getDepartment());

            // 3
            session.beginTransaction();

//            Employee employee = session.find(Employee.class, 2);
//            session.remove(employee);

            Department department = session.find(Department.class, 5);
            session.remove(department);


            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        } finally {
            Objects.requireNonNull(session).close();
            factory.close();
        }
    }
}


