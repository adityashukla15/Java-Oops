//on: Method overriding occurs when a child class provides its own implementation of a method already defined in the parent class.
class Animal{
    void sound(){
        System.out.println("Animal is barking");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog is bhau bhau");
    }
}

public class Overriding{
    public static void main(String args[]){
        Dog d=new Dog();
        d.sound();
    }
}