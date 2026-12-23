public class FinalObj{

    String name="Aditya";
    public static void main(String[] args) {
        final FinalObj f=new FinalObj();
        System.out.println(f.name);
        f.name="Rohan";
        f=new FinalObj();
    }
}

//Final object does not mean the object becomes completely unchangeable. It means its reference cannot point to another object.
