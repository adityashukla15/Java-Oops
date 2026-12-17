class Car {
    String brand;
    int price;

    void carDetails() {
        System.out.println("Car brand is " + brand);
        System.out.println("Car price is " + price);
    }
}
public class Classes {
    public static void main(String args[]) {
        Car c1 = new Car();
        c1.brand = "Bmw";
        c1.price = 200000;
        c1.carDetails();
    }
}