class Account{
    private int balance=4000;
    public int getBalance(){
        return balance;
    }
    public void deposit(int amount){
         if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: " + amount);
        }
    }
}

public class Encapsulation{
    public static void main(String args[]){
        Account a1=new Account();
        a1.deposit(100);
        System.out.println(a1.getBalance());
    }
}

//Encapsulation is the process of wrapping data (variables) and methods into a single unit (class) and protecting data from direct access using private variables.