//When a child class overrides a parent class method and the method call is decided at runtime, it is called runtime polymorphism.

class Animal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class RuneTime{
    public static void main(String[] args) {

        Animal obj = new Dog();

        obj.sound();
    }
}
