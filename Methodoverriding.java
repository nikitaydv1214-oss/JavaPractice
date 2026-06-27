class Base{
void sound(){
    System.out.println("dog barks");
}
}
class Derived extends Base{
    void sound(){
        System.out.println("cat meows");
}
}
public class Methodoverriding{
    public static void main(String[]args){
        Base b = new Derived();
        b.sound();
    }
}