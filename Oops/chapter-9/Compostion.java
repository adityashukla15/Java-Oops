//Composition is a relationship between two classes where one class contains an object of another class, and the contained object depends on the owner for its lifecycle.
class Engine {
    void start() {
        System.out.println("Engine is starting.....");
    }
}

class Car {
    Engine e = new Engine();

    void startCar() {
        e.start();
    }
}

public class Compostion {
    public static void main(String[] args) {
        Car c = new Car();
        c.startCar();
    }
}
