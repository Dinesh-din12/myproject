class Dog{
    String name="puppy";
    String color="black";
    int age=3;
void barks(){
    System.out.println("bow...bow...");
}
}
public class Hello{
    public static void main(String args[]){
        Dog d=new Dog();
          d.barks();
    }
}