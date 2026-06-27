class Demo{
    private int id;
    public String name;
    public void set(int a,String b){
         id = a;
         name =  b;
    }
    public void get(){
        System.out.println("my id is"+id);
        System.out.println("my name is"+name);
    }
}
public class Encapsulation{
    public static void main(String[]args){
        Demo d = new Demo();
       // d.id = 94; error as private not accesible
       d.name = "riya";// name is riya
        d.set(94,"nikita");//thren name is nikita
         d.name = "riya";//then becomes riya
        d.get();
    }
}