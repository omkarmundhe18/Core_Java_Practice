public class ConstructorExample {

    int id;
    String name;

    // No-Argument Constructor
    ConstructorExample() {
        id = 101;
        name = "Omkar";
    }

    // Display Method
    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }

    public static void main(String[] args) {

        ConstructorExample s1 = new ConstructorExample();

        s1.display();
    }
}