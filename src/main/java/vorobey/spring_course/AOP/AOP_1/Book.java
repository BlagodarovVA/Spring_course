package vorobey.spring_course.AOP.AOP_1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Book {

    @Value("Преступление и наказание")
    private String name;

    public String getName() {
        return name;
    }
}
