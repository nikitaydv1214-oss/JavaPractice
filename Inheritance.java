// // // // // //single inheritance
// //  class Base{
// //     void sound(){
// //         System.out.println("dog barks");
// //     }
// // }
// // class Derived extends Base{
// //     void sleep(){
// //         System.out.println("dog is sleeping");
// //     }
// // }
// // public class Inheritance{
// //     public static void main(String[]args){
// //         Derived d = new Derived();
// //         d.sound();
// //         d.sleep();
// //     }
// // }


// // // // //multilevel inheritance
// //  class Base{
// //     void sound(){
// //         System.out.println("dog barks");
// //     }
// // }
// // class Derived extends Base{
// //     void sleep(){
// //         System.out.println("dog is sleeping");
// //     }
// // }
// // class Derived1 extends Derived{
// //     void bark(){
// //         System.out.println("dog is playing football");
// //     }
// // }
// // public class Inheritance{
// //     public static void main(String[]args){
// //         System.out.println("Name = Nikita Yadav; Rollno =240010130094");
// //         Derived1 d = new Derived1();
// //         d.sound();
// //         d.sleep();
// //         d.bark();
// //     }
// // }


// // // //hierarichal inheritance
//  class Base{
//     void sound(){
//         System.out.println("dog barks");
//     }
// }
// class Derived extends Base{
//     void sleep(){
//         System.out.println("dog is sleeping");
//     }
// }
// class Derived1 extends Base{
//     void bark(){
//         System.out.println("dog is playing football");
//     }
// }
// public class Inheritance{
//     public static void main(String[]args){
//         System.out.println("Name = Nikita Yadav; Roll NO = 240010130094");
//         Derived d = new Derived();
//         Derived1 d1 = new Derived1();
//         d.sound();
//         d.sleep();
//         d1.bark();
//         d1.sound();
//         ////d1.sleep();///not possible as derived1 does not contaion derived class
//     }
// }



// // //multiple inheritance
  interface Mother{
    void sound1();
 }
 interface Father{
    void sound2();
 }
 class Child implements Mother , Father{
   public void sound1(){
        System.out.println("hii i am mother");
    }
    public void sound2(){
        System.out.println("hii i am father");
    }
 }

public class Inheritance{
    public static void main(String[] args){
        Child c = new Child();
        c.sound1();
        c.sound2();
           }
}




