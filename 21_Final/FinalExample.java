public class FinalExample {

    // 1. Final Variable
    final int MAX_MARKS = 100;

    // Normal Variable
    int marks;

    // Constructor
    FinalExample(int marks) {
        this.marks = marks;
    }

    // 2. Final Method
    final void displayCollege() {
        System.out.println("College: Pratibha College");
    }

    // Normal Method
    void displayMarks() {
        System.out.println("Marks: " + marks);
        System.out.println("Maximum Marks: " + MAX_MARKS);
    }

    public static void main(String[] args) {

        // Creating Object
        FinalExample s1 = new FinalExample(85);

        // Accessing Final Variable
        System.out.println("Maximum Marks: "
                + s1.MAX_MARKS);

        // Calling Methods
        s1.displayCollege();
        s1.displayMarks();

        // Final Variable cannot be changed
        // s1.MAX_MARKS = 200; // Compilation Error

        // Final Method cannot be overridden
        // in a child class.

        System.out.println("Final Keyword Example Completed");
    }
}

// 3. Final Class
final class Demo {

    void show() {
        System.out.println("This is Final Class");
    }
}