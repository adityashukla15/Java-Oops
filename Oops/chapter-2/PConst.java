class Student{
    int age;
    int salary;
    Student(int age,int salary){
        this.age=age;
        this.salary=salary;
    }
    void display(){
         System.out.println("age :" + age);
        System.out.println("salary: " + salary);
    }
}
public class PConst {
    public static void main(String args[]) {

        Student s1 = new Student(18, 2100);

        s1.display();
    }
}

// - Parameterized constructor accepts arguments.
// - this refers to the current object.
// - this helps differentiate instance variables from constructor parameters.
// Exam Trick
// this.variable = parameter;

// Left side = Object variable.

// Right side = Constructor parameter.