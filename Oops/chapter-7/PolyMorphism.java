//olymorphism means one thing having many forms. In Java, it allows the same method name to perform different tasks.

class Calculator {

    void calculate() {
        System.out.println("Performing calculation");
    }
}

class Addition extends Calculator {

    void calculate() {
        System.out.println("Addition: " + (10 + 20));
    }
}



class Multiplication extends Calculator {

    void calculate() {
        System.out.println("Multiplication: " + (10 * 20));
    }
}

public class PolyMorphism {

    public static void main(String[] args) {

        Calculator obj;
        

        obj = new Addition();
        obj.calculate();

        obj = new Multiplication();
        obj.calculate();
    }
}