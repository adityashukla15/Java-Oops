//An abstract class is a class declared with the abstract keyword that cannot be instantiated directly.

abstract class Vechile{
    void start(){
        System.out.println("Vechile is starting");
    }
}

class Car extends Vechile{

}
public class AbstractClass{
    public static void main(String args[]){
        Car c=new Car();
        c.start();
    }
}