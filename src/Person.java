import java.util.*;

public class Person {

    String name;
    String gender;
    Person mother;
    Person father;
    Person spouse;
    List<Person> children;

    public Person(String name, String gender) {
        this.name = name;
        this.gender = gender;
        this.children = new ArrayList<>();
    }

}