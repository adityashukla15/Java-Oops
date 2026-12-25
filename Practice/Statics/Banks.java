class Bank{
    static String bankName;

    String accountHolder;
    int balance;

    Bank(String accountHolder,int balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
    }

    static void displayBank(){
        System.out.println("Bank" + bankName);
    }

    void displayDetails(){
        System.out.println("AccountHolder" + accountHolder);
        System.out.println("Balance" + balance);
        System.out.println("Bank" + bankName);
    }
}

public class Banks{
    public static void main(String arg[]){
        Bank b= new Bank("Aditya",200000);
        b.displayDetails();
        Bank.displayBank();
    }
}