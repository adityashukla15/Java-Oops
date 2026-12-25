
package AcessModifiers;

public class Person {

    // Private variable
    private String name = "Aditya";

    // Default variable
    int age = 21;

    // Protected variable
    protected String city = "Kolkata";

    // Public variable
    public String country = "India";


    // Public method to access private variable
    public void displayPrivate() {
        System.out.println("Name: " + name);
    }

    // Default method
    void displayDefault() {
        System.out.println("Age: " + age);
    }

    // Protected method
    protected void displayProtected() {
        System.out.println("City: " + city);
    }

    // Public method
    public void displayPublic() {
        System.out.println("Country: " + country);
    }
}
