//The super keyword is used to refer to the immediate parent class object.

class Animal {

    String name = "Animal";

    void display() {
        System.out.println("Parent class method");
    }
}

class Dog extends Animal {

    String name = "Dog";

    void show() {

        System.out.println(super.name);

        super.display();
    }
}

public class Super {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.show();
    }
}