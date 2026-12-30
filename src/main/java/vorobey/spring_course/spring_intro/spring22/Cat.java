package vorobey.spring_course.spring_intro.spring22;

//@Component("catBean")
public class Cat implements Pet {

    public Cat() {
        System.out.println("Cat bean is created");
    }

    @Override
    public void say() {
        System.out.println("Ooo long Jonson");
    }
}
