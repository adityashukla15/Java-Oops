package AcessModifiers;


public class Main {

    public static void main(String[] args) {

        Person p = new Person();

        // Accessing variables
        // System.out.println(p.name); // ERROR: private

        System.out.println("Age: " + p.age);
        System.out.println("City: " + p.city);
        System.out.println("Country: " + p.country);

        System.out.println("----------------");

        // Accessing methods
        p.displayPrivate();
        p.displayDefault();
        p.displayProtected();
        p.displayPublic();
    }
}

