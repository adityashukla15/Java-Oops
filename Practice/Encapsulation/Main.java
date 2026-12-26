class Bank{
    private long accountNumber;
    private double balance;
    
    Bank(long accountNumber,double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    public void deposit(double amount){
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } 
        else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
        else {
            System.out.println("Insufficient Balance!");
        }
    }
    public double getBalance() {
        return balance;
    }

    public void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

public class Main{
    public static void main(String[] args) {
        Bank account=new Bank(123456789, 5000);
        account.displayAccount();

        System.out.println("------------------");

        // Deposit
        account.deposit(2000);

        // Withdraw
        account.withdraw(1500);

        // Insufficient balance test
        account.withdraw(10000);

        System.out.println("------------------");

        // Using getter
        System.out.println("Final Balance: " + account.getBalance());

    }
}
