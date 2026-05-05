import java.util.Scanner;

public class Main {
    private static Group company = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            showMenu();
            choice = scanner.nextLine();

            try {
                if (choice.equalsIgnoreCase("q")) {
                    break;
                } else if (choice.equals("1")) {
                    createOrganization();
                    company.print(0);
                } else if (choice.equals("2")) {
                    addPerson(scanner);
                } else if (choice.equals("3")) {
                    removePerson(scanner);
                } else {
                    throw new OrgException("Invalid menu choice.");
                }
            } catch (OrgException e) {
                System.out.println("ERROR: " + e.getMessage());
            }

        } while (true);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("Organization management system");
        System.out.println("------------------------------");
        System.out.println();
        System.out.println("1. Create and print hard coded organization");
        System.out.println("2. Print organization, add person to it and finally print it");
        System.out.println("3. Print organization, remove person from it and finally print it");
        System.out.println("Q. Quit the application");
        System.out.println();
        System.out.print("Your choice: ");
    }

    private static void createOrganization() {
        company = new Group("Head Office", "Alice Johnson");

        Group engineering = new Group("Engineering", "Bob Smith");
        engineering.add(new Person("Charlie Brown"));
        engineering.add(new Person("Diana Prince"));

        Group design = new Group("Design", "Eva Green");
        design.add(new Person("Frank Ocean"));

        Group hr = new Group("Human Resources", "Grace Lee");
        hr.add(new Person("Henry Ford"));

        company.add(engineering);
        company.add(design);
        company.add(hr);
    }

    private static void addPerson(Scanner scanner) throws OrgException {
        if (company == null) {
            throw new OrgException("Create organization first.");
        }

        company.print(0);

        System.out.print("Give group name: ");
        String groupName = scanner.nextLine();

        System.out.print("Give person name: ");
        String personName = scanner.nextLine();

        if (!isValidName(personName)) {
            throw new OrgException("Invalid name format.");
        }

        Group target = findGroup(company, groupName);

        if (target == null) {
            throw new OrgException("Group not found.");
        }

        target.add(new Person(personName));
        System.out.println();
        company.print(0);
    }

    private static void removePerson(Scanner scanner) throws OrgException {
        if (company == null) {
            throw new OrgException("Create organization first.");
        }

        company.print(0);

        System.out.print("Give person name: ");
        String personName = scanner.nextLine();

        if (!isValidName(personName)) {
            throw new OrgException("Invalid name format.");
        }

        Person person = findPerson(company, personName);

        if (person == null) {
            throw new OrgException("Person not found.");
        }

        Group parent = person.getParent();
        parent.remove(person);

        System.out.println();
        company.print(0);
    }

    private static Group findGroup(Group current, String name) {
        if (current.getName().equals(name)) {
            return current;
        }

        for (Unit unit : current.getMembers()) {
            if (unit instanceof Group) {
                Group found = findGroup((Group) unit, name);

                if (found != null) {
                    return found;
                }
            }
        }

        return null;
    }

    private static Person findPerson(Group current, String name) {
        for (Unit unit : current.getMembers()) {
            if (unit instanceof Person && unit.getName().equals(name)) {
                return (Person) unit;
            }

            if (unit instanceof Group) {
                Person found = findPerson((Group) unit, name);

                if (found != null) {
                    return found;
                }
            }
        }

        return null;
    }

    private static boolean isValidName(String name) {
        String[] parts = name.split(" ");

        if (parts.length != 2) {
            return false;
        }

        for (String part : parts) {
            if (part.isEmpty()) {
                return false;
            }

            if (!Character.isUpperCase(part.charAt(0))) {
                return false;
            }

            for (int i = 1; i < part.length(); i++) {
                if (!Character.isLowerCase(part.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }
}