class Animal{
    String name ="  Nikita";//data type
    Animal(){//constructor
        System.out.println("Animal Constructor called.");
    }
void show(){
    System.out.println("This is Animal class");
}
}
class Dog extends Animal{
    String name1 = "Yadav";
    Dog(){
        super();//call animal claas construtcor
        System.out.println("Dog class constructor");
    }
    void display(){
        System.out.println("Base constructor name is"+super.name);
        System.out.println("Derived class constructor name is"+ name1);
        super.show();
    }
}
public class Super1{
    public static void main(String [] args){
        Dog  d = new Dog();
        d.display();
    }
}