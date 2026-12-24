//A default method is a method inside an interface that has a body and provides a ready-made implementation to implementing classes.
interface Vechile{
    void start();
    default void stop(){
        System.out.println("Vechile Stopped");
    }
}

class Car implements  Vechile{
    @Override
    public void start(){
        System.out.println("Car Started...");
    }
}

public class Default{
    public static void main(String[] args) {
        Car c=new Car();
        c.start();
        c.stop();
    }
}
