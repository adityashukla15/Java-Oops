class Student{
    String name = "Aditya";
    int age = 21;

   
}

public class ObjectClass {
    public static void main(String args[]){
    Student s1 = new Student();
    Student s2 = new Student();
    System.out.println(s1.getClass());
    System.out.println(s1.equals(s2));

    System.out.println(s1.hashCode());

    System.out.println(s1.toString());
    }
    
}
