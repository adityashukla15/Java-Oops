//When multiple methods have the same name but different parameters in the same class, it is called compile-time polymorphism.
//Method Overloading
class Calculator{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
}

public class CompileTime{
    public static void main(String[] args) {
       Calculator c=new Calculator();
       System.out.println(c.add(1, 2));
       System.out.println(c.add(1, 2,3));
    }
}