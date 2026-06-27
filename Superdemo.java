// //acces parent variable using super
// class Parent{
    
//     int x = 10;
// }
// class Child extends Parent{
//     int x = 20;
//     void show(){
//         System.out.println(x);
//         System.out.println(super.x);
//         }
// }
// public class Superdemo{
//     public static void main(String [] args){
//         Child c = new Child();
//         c.show();
//     }
// }



// //acces parent method using super
// class Parent{
    
//     void show(){
//         System.out.println("i am parent class");
//     }
// }
// class Child extends Parent{
//         void show(){
//         System.out.println("i am child class");;
//         }
//         void display(){
//             show();
//             super.show();
//         }
// }
// public class Superdemo{
//     public static void main(String [] args){
//         Child c = new Child();
//         c.display();
//     }
// }





//acces parent constructor using super
class Parent{
    
    Parent(){
        System.out.println("i am parent clss");
    }
}
class Child extends Parent{
   Child(){
    super();
    System.out.println(" i am child class");
   }
}
public class Superdemo{
    public static void main(String [] args){
        Child c = new Child();
       
    }
}