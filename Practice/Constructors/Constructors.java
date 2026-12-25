class Employee{
    String name;
    int id;
    float salary;
    Employee(String name, int id,float salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
    }
    void display(){
        System.out.println("Employee name" + name);
        System.out.println("Employee id" + id);
        System.out.println("Employee salary" + salary);
    }
}

public class Constructors{
    public static void main(String args[]){
        Employee e=new Employee("Aditya", 5002, 300000);
        e.display();
    }
}
