//A static block is used to initialize static variables and executes automatically when the class is initialized.

class StaticBlock{
    static  String college;
    static{
        college="Techno";
        System.out.println("Static Block executed");
    }
  public static void main(String[] args) {

        System.out.println(college);
    }
}
//The static block executes automatically before the main() method when the class is initialized.