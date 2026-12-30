package vorobey.spring_course.hibernate.hibernate_one_to_many_bi;

import vorobey.spring_course.hibernate.hibernate_one_to_many_bi.entity.Department;
import vorobey.spring_course.hibernate.hibernate_one_to_many_bi.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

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
//            Department dep = new Department("Sales", 800, 1500);
//            Employee emp1 = new Employee("Valery", "Blagodarov", 800);
//            Employee emp2 = new Employee("Elena", "Smirnova", 1500);
//            Employee emp3 = new Employee("Fedor", "Sumkin", 1100);
//
//            dep.addEmployeeToDepartment(emp1);
//            dep.addEmployeeToDepartment(emp2);
//            dep.addEmployeeToDepartment(emp3);
//
//            session.beginTransaction();
//
//            session.persist(dep);

            // 2
            session.beginTransaction();

            System.out.println("Get department:");
            Department department = session.find(Department.class, 6);

            System.out.println("Show department:");
            System.out.println(PURPLE + department);

            // Подгрузка работников при LAZY загрузке, если сессия уже закрыта (после комита)
//            department.getEmps().get(0);

            System.out.println(RESET + "Show employees of the department:");
            System.out.println(PURPLE + department.getEmps());

//            Employee employee = session.find(Employee.class, 1);
//            System.out.println(RESET + employee);
//            System.out.println(employee.getDepartment());

            // 3
//            session.beginTransaction();
//
//            Employee employee = session.find(Employee.class, 4);
//            session.remove(employee);













            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        } finally {
            Objects.requireNonNull(session).close();
            factory.close();
        }
    }
}


