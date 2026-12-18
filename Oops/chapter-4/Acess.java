class Student{
    public String name="Aditya";
    private int age=19;
    protected  String course="Cse";
    String college = "TIU"; 
     public void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("College: " + college);
    }
}

public class Acess{
    public static void main(String args[]){
        Student s1 = new Student();
        System.out.println(s1.name);
       // System.out.println(s1.age); compile time error aas it is pvt variable
    }
}

//1. Private: Accessible only inside the same class.
// 2. Default: Accessible within the same package. No keyword is required.
// 3. Protected: Accessible within the same package and in subclasses in other packages.
// 4. Public: Accessible from anywhere, subject to normal Java access rules.