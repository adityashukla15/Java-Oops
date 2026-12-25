class Shape{
    float radius;
    float height;

    Shape(float radius,float height){
        this.radius=radius;
        this.height=height;
    }

    void area(){
        System.out.println(radius*height);
    }
    final  void display(){
        System.out.prinln("Class Shape");
    }

}

final class  Circle extends Shape{
    void display(){
        System.out.println("Circle shape");
    }
     void CircleDetails(){
        System.out.println("Circle printed");
     }
}

public class Finals{
    public static void main(String args[]){
        Shape s=new Shape(2,3);
        s.area();
        Circle c= new Circle();
        c.display();
        final double PI = 3.14159;
        System.out.println("Value of PI: " + PI);
        PI = 3.14; 
    }
}
