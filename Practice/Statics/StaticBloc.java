
class Demo{
    static{
        System.out.println("Static Block executed");
    }
    Demo(){
        System.out.println("Constructor executed");
    }
}

public class StaticBloc{
    public static void main(String args[]){
        System.out.println("Main method executed");
        Demo d1=new Demo();
        Demo d2=new Demo();
        Demo d3=new Demo();
    }
}