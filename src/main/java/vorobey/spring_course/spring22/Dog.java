package vorobey.spring_course.spring22;

import vorobey.spring_course.spring_introduction.Pet;

//@Component
//@Scope("prototype")
// beanID - dog
public class Dog implements Pet {
    private String name;

    public Dog() {
        System.out.println("Dog bean is created");
    }

    @Override
    public void say(){
        System.out.println("Ауффф!");
    }

}
