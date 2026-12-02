public class StaticExample {

    // 1. Static Variable
    static String college = "Pratibha College";

    // 2. Static Block
    static {
        System.out.println("Static Block Executed");
    }

    // Non-static Variables
    int id;
    String name;

    // Constructor
    StaticExample(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Static Method
    static void collegeDetails() {
        System.out.println("College: " + college);
    }

    // 4. Non-static Method
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("College: " + college);
    }

    // 5. Static Nested Class
    static class Department {

        void showDepartment() {
            System.out.println("Department: Computer Science");
        }
    }

    // Main Method
    public static void main(String[] args) {

        System.out.println("Main Method Started");

        // Access Static Variable using Class Name
        System.out.println("College Name: "
                + StaticExample.college);

        // Access Static Method using Class Name
        StaticExample.collegeDetails();

        // Creating First Object
        StaticExample s1 =
                new StaticExample(101, "Omkar");

        // Creating Second Object
        StaticExample s2 =
                new StaticExample(102, "Yogesh");

        // Display First Student
        System.out.println("\nFirst Student:");
        s1.display();

        // Display Second Student
        System.out.println("\nSecond Student:");
        s2.display();

        // Access Static Nested Class
        StaticExample.Department d =
                new StaticExample.Department();

        d.showDepartment();
    }
}