abstract class Animal{
    abstract void sound();
    void sleep(){
        System.out.println("dog is sleeping");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
}
public class AbstractDEMO{
public static void main(String[]args){
    Dog d = new Dog();
    System.out.println("Name = Nikita yadav");
    d.sound();
    d.sleep();
}
}
