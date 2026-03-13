import java.util.*;

public class FamilyTree {

    Map<String, Person> members = new HashMap<>();

    public Person findPerson(String name) {
        return members.get(name);
    }

    public void addPerson(Person person) {
        members.put(person.name, person);
    }

    public String addChild(String motherName, String childName, String gender) {

        Person mother = findPerson(motherName);

        if (mother == null) {
            return "PERSON_NOT_FOUND";
        }

        if (!mother.gender.equalsIgnoreCase("Female")) {
            return "CHILD_ADDITION_FAILED";
        }

        Person child = new Person(childName, gender);
        child.mother = mother;
        child.father = mother.spouse;

        mother.children.add(child);

        if (mother.spouse != null) {
            mother.spouse.children.add(child);
        }

        addPerson(child);

        return "CHILD_ADDED";
    }
}