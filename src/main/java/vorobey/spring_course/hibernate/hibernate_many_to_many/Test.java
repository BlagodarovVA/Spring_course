package vorobey.spring_course.hibernate.hibernate_many_to_many;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import vorobey.spring_course.hibernate.hibernate_many_to_many.entity.Child;
import vorobey.spring_course.hibernate.hibernate_many_to_many.entity.Section;

public class Test {

    public static final String GREEN = "\u001B[38;5;46m";
    public static final String RED = "\u001B[31m";
    public static final String PURPLE = "\u001b[38;5;135m";
    public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Child.class)
                .addAnnotatedClass(Section.class)
                .buildSessionFactory();

        Session session = null;

        try {
            session = factory.getCurrentSession();

            // 1
//            Section section1 = new Section("Footbal");
//            Child child1 = new Child("Valery", 5);
//            Child child2 = new Child("Sergey", 6);
//            Child child3 = new Child("Nastya", 7);
//
//            section1.addChildToSection(child1);
//            section1.addChildToSection(child2);
//            section1.addChildToSection(child3);
//
//            session.beginTransaction();
//
//            session.persist(section1);


            // 2
//            Section section1 = new Section("Volleyball");
//            Section section2 = new Section("Chess");
//            Section section3 = new Section("Math");
//            Child child1 = new Child("Igor", 10);
//
//            child1.addSectionToChild(section1);
//            child1.addSectionToChild(section2);
//            child1.addSectionToChild(section3);

//            session.beginTransaction();
//            session.persist(child1);

            // 3
//            session.beginTransaction();
//
//            Section section = session.find(Section.class, 1);
//            System.out.println(PURPLE + section);
//            System.out.println(RESET + section.getChildren());

            // 4
//            session.beginTransaction();
//
//            Child child = session.find(Child.class, 4);
//            System.out.println(PURPLE + child);
//            System.out.println(RESET + child.getSections());

            // 5
//            session.beginTransaction();
//
//            Section section = session.find(Section.class, 5);
//            session.remove(section);

            // 6
            session.beginTransaction();

            Child child = session.find(Child.class, 5);
            session.remove(child);



            session.getTransaction().commit();
            System.out.println(GREEN + "Done!");
        }
        finally {
            session.close();
            factory.close();
        }
    }
}
