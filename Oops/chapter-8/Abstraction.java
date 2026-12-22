//Abstraction is the process of hiding implementation details and showing only essential features to the user.
abstract class ATM {

    abstract void withdraw();
}

class SBI extends ATM {

    void withdraw() {
        System.out.println("Money withdrawn successfully");
    }
}

public class Abstraction{
    public static void main(String args[]){
        ATM a=new SBI();
        a.withdraw();
    }
}