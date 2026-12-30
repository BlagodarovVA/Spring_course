package vorobey.spring_course.AOP.AOP_28;

import org.springframework.stereotype.Component;

@Component
public class SchoolLibrary extends AbstractLibrary{

    public void getBook() {
        System.out.println("-> Мы берём книгу из SchoolLibrary");
    }
}
