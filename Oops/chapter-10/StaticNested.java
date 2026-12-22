//A static nested class is a class declared inside another class using the static keyword, and it can be created without an object of the outer class.
class StaticNested{
    static class Inner{
        void display(){
            System.out.println("Inner class executed");
        }
    }
    public static void main(String args[]){
        StaticNested.Inner  obj=new StaticNested.Inner();
          obj.display();

    }
}
//n: The Inner class is declared static, so we can create its object using Outer.Inner without creating an object of Outer