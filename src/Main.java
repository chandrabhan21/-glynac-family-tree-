import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please provide input file");
            return;
        }

        FamilyTree tree = new FamilyTree();

        Person king = new Person("Arthur", "Male");
        Person queen = new Person("Margaret", "Female");

        king.spouse = queen;
        queen.spouse = king;

        tree.addPerson(king);
        tree.addPerson(queen);

        String filePath = args[0];

        try {

            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(" ");

                if (parts[0].equals("ADD_CHILD")) {

                    String result = tree.addChild(parts[1], parts[2], parts[3]);
                    System.out.println(result);

                }

                else if (parts[0].equals("GET_RELATIONSHIP")) {

                    Person person = tree.findPerson(parts[1]);

                    if (person == null) {
                        System.out.println("PERSON_NOT_FOUND");
                        continue;
                    }

                    String relation = parts[2];

                    List<String> result = new ArrayList<>();

                    switch (relation) {

                        case "Siblings":
                            result = RelationshipService.getSiblings(person);
                            break;

                        case "Son":
                            result = RelationshipService.getChildren(person, "Male");
                            break;

                        case "Daughter":
                            result = RelationshipService.getChildren(person, "Female");
                            break;

                        case "Maternal-Aunt":
                            result = RelationshipService.getMaternalAunt(person);
                            break;

                        case "Maternal-Uncle":
                            result = RelationshipService.getMaternalUncle(person);
                            break;

                        case "Paternal-Aunt":
                            result = RelationshipService.getPaternalAunt(person);
                            break;

                        case "Paternal-Uncle":
                            result = RelationshipService.getPaternalUncle(person);
                            break;

                        case "Sister-In-Law":
                            result = RelationshipService.getSisterInLaw(person);
                            break;

                        case "Brother-In-Law":
                            result = RelationshipService.getBrotherInLaw(person);
                            break;
                    }

                    if (result.isEmpty()) {
                        System.out.println("NONE");
                    } else {
                        System.out.println(String.join(" ", result));
                    }

                }

            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}