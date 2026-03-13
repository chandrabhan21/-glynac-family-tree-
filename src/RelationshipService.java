import java.util.*;

public class RelationshipService {

    public static List<String> getSiblings(Person person) {

        List<String> siblings = new ArrayList<>();

        if (person.mother == null) return siblings;

        for (Person child : person.mother.children) {
            if (!child.name.equals(person.name)) {
                siblings.add(child.name);
            }
        }

        return siblings;
    }

    public static List<String> getChildren(Person person, String gender) {

        List<String> result = new ArrayList<>();

        for (Person child : person.children) {
            if (child.gender.equalsIgnoreCase(gender)) {
                result.add(child.name);
            }
        }

        return result;
    }

    public static List<String> getMaternalAunt(Person person) {

        List<String> result = new ArrayList<>();

        if (person.mother == null || person.mother.mother == null) return result;

        Person grandmother = person.mother.mother;

        for (Person child : grandmother.children) {

            if (child.gender.equalsIgnoreCase("Female")
                    && !child.name.equals(person.mother.name)) {

                result.add(child.name);
            }
        }

        return result;
    }

    public static List<String> getMaternalUncle(Person person) {

        List<String> result = new ArrayList<>();

        if (person.mother == null || person.mother.mother == null) return result;

        Person grandmother = person.mother.mother;

        for (Person child : grandmother.children) {

            if (child.gender.equalsIgnoreCase("Male")
                    && !child.name.equals(person.mother.name)) {

                result.add(child.name);
            }
        }

        return result;
    }

    public static List<String> getPaternalAunt(Person person) {

        List<String> result = new ArrayList<>();

        if (person.father == null || person.father.mother == null) return result;

        Person grandmother = person.father.mother;

        for (Person child : grandmother.children) {

            if (child.gender.equalsIgnoreCase("Female")
                    && !child.name.equals(person.father.name)) {

                result.add(child.name);
            }
        }

        return result;
    }

    public static List<String> getPaternalUncle(Person person) {

        List<String> result = new ArrayList<>();

        if (person.father == null || person.father.mother == null) return result;

        Person grandmother = person.father.mother;

        for (Person child : grandmother.children) {

            if (child.gender.equalsIgnoreCase("Male")
                    && !child.name.equals(person.father.name)) {

                result.add(child.name);
            }
        }

        return result;
    }

    public static List<String> getSisterInLaw(Person person) {

        List<String> result = new ArrayList<>();

        if (person.spouse != null && person.spouse.mother != null) {

            for (Person child : person.spouse.mother.children) {

                if (!child.name.equals(person.spouse.name)
                        && child.gender.equalsIgnoreCase("Female")) {

                    result.add(child.name);
                }
            }
        }

        if (person.mother != null) {

            for (Person sibling : person.mother.children) {

                if (!sibling.name.equals(person.name)
                        && sibling.spouse != null
                        && sibling.spouse.gender.equalsIgnoreCase("Female")) {

                    result.add(sibling.spouse.name);
                }
            }
        }

        return result;
    }

    public static List<String> getBrotherInLaw(Person person) {

        List<String> result = new ArrayList<>();

        if (person.spouse != null && person.spouse.mother != null) {

            for (Person child : person.spouse.mother.children) {

                if (!child.name.equals(person.spouse.name)
                        && child.gender.equalsIgnoreCase("Male")) {

                    result.add(child.name);
                }
            }
        }

        if (person.mother != null) {

            for (Person sibling : person.mother.children) {

                if (!sibling.name.equals(person.name)
                        && sibling.spouse != null
                        && sibling.spouse.gender.equalsIgnoreCase("Male")) {

                    result.add(sibling.spouse.name);
                }
            }
        }

        return result;
    }

}