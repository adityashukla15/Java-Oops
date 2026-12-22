//static method belongs to the class and can be called without creating an object.

public class StaticMethod{
    static  void add(){
        System.out.println(10+20);
    }
    public  static void main(String args[]){
        StaticMethod.add();
    }
}
//add() is a static method, so we can call it directly using the class name StaticMethod.