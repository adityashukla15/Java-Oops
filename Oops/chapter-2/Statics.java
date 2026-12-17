class Student{
   static String college="Techno India University";
  static void display() {
               System.out.println("College: " + college);
    }
}


public class Statics{
    public static void main(String args[]){
        Student.display();
    }
}

//Static is a keyword in Java that belongs to the class rather than an object.
//It means we can access static variables and methods using the class name without creating an object.
