
//The this keyword refers to the current object. It is used to access the current object's variables and methods.
class Student{
    String name;
    int age;
    Student(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}


public class This{

    public static void main(String args[]){
        Student s1 = new Student("Aditya", 21);

        s1.display();
    }
}
//- this.name refers to the instance variable.
// - name refers to the constructor parameter.
// - this.age refers to the instance variable.
// - age refers to the constructor parameter.