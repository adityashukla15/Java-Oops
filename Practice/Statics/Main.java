
class Student {

    // Static variable (shared by all objects)
    static String collegeName = "Techno India University";

    // Instance variables (separate for every object)
    String name;
    int rollNo;

    // Constructor
    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Static method
    static void displayCollege() {
        System.out.println("College Name: " + collegeName);
    }

    // Non-static method
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + collegeName);
        System.out.println("--------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        // Creating three objects
        Student s1 = new Student("Aditya", 101);
        Student s2 = new Student("Rahul", 102);
        Student s3 = new Student("Aman", 103);

        // Calling static method using class name
        Student.displayCollege();

        System.out.println();

        // Calling non-static methods using objects
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}
