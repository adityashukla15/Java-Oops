//A Record is a special type of class used to store data with less boilerplate code.
record Student(String name, int age) {

}

public class Records{
    public static void main(String args[]){
        Student s1=new Student("Aditya",21);
         System.out.println("Name: " + s1.name());
        System.out.println("Age: " + s1.age());
    }
}
/*
Important: Records automatically provide:
- Constructor
- Accessor methods
- equals()
- hashCode()
- toString()

Record components are final, so their values cannot be reassigned after object creation.
 */