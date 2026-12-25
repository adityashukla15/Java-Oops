class Employee{
static String companyName="TCS";

String employeeName;
int salary;

Employee(String employeeName,int salary){
    this.employeeName=employeeName;
    this.salary=salary;
}

static void displayCompany(){
   System.out.println("Company" + companyName);
}

void displayDetails(){
    System.out.println("Name" + employeeName);
    System.out.println("Salary" + salary);
    System.out.println("Company" + companyName);
}

}

public class Statics2{
    public static void main(String args[]){
        Employee e1=new Employee("Aditya", 2000);
        e1.displayDetails();
        Employee.displayCompany();
    }
}
