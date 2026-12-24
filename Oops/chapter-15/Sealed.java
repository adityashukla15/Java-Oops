
//A sealed class restricts which classes can inherit or extend it. In simple words, we decide exactly which classes are allowed to become its child classes
sealed class Animal permits Dog,Cat{
    void eat() {
        System.out.println("Animal is eating");
    }
}

final class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

final class Cat extends Animal {
    void meow() {
        System.out.println("Cat is meowing");
    }
}

public class Sealed{
    public static void main(String args[]){
        Dog d = new Dog();
        d.eat();
        d.bark();

        Cat c = new Cat();
        c.eat();
        c.meow();
    }
}
/*
A sealed class restricts which classes can inherit or extend it. In simple words, we decide exactly which classes are allowed to become its child classes */