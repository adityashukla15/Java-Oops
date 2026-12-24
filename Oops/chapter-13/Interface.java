//An interface is a blueprint of a class that defines methods which implementing classes must provide implementations for.

interface Animal{
    void sound();
    void eat();
}

class Dog implements  Animal{
    @Override
    public void sound(){
        System.out.println("Dog Barks");
    }

    @Override
    public void eat(){
        System.out.println("Dog is eating .....");
    }
}

public class Interface{
    public static void main(String[] args) {
        Dog d=new Dog();
        d.sound();
        d.eat();
    }
}
