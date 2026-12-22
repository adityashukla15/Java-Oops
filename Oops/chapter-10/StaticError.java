class StaticError {

    String name = "Aditya";  // Non-static variable

    static void display() {

        System.out.println(name);  // Error
    }

    public static void main(String[] args) {

        display();
    }
}
// //Why does this error occur?
// - name is a non-static variable, so it belongs to an object.
// - display() is a static method, so it belongs to the class.
// - A static method cannot directly access a non-static variable because it does not automatically have an object reference.


//correct code
/*class Student {

    String name = "Aditya";

    static void display() {

        Student s = new Student();

        System.out.println(s.name);
    }

    public static void main(String[] args) {

        display();
    }
} */