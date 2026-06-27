// // // // public class Multithreading extends Thread{
// // // //     public void run(){
// // // //         for(int i =1;i<=5;i++){
// // // //             System.out.println("hii");
// // // //         }
// // // //     }
// // // //     public static void main(String[] args){
// // // //         Multithreading m = new Multithreading();
// // // //         m.start();
// // // //     }
// // // // }




// // // class Thread1 extends Thread{
// // //    public void run(){
// // //         for(int i =1;i<=5;i++){
// // //             System.out.println("hii");
// // //         }
// // //     } 
// // // }
// // // class Thread2 extends Thread{
// // //    public void run(){
// // //         for(int i =1;i<=5;i++){
// // //             System.out.println("hello");
// // //         }
// // //     } 
// // // }
// // // public class Multithreading extends Thread{

// // //     public static void main(String[] args){
// // //         Thread1 t = new Thread1();
// // //         Thread2 m = new Thread2();
// // //         t.setPriority(1);
// // //         m.setPriority(Thread.MAX_PRIORITY);
// // //         t.start();
// // //         m.start();
// // //     }
// // // }



// // class Thread1 extends Thread{
// //    public void run(){
// //         for(int i =1;i<=5;i++){
// //             System.out.println("hii");
// //              try{
// //                 Thread.sleep(500);
// //             }
// //             catch(Exception e){};
// //         }
// //     } 
// // }
// // class Thread2 extends Thread{
// //    public void run(){
// //         for(int i =1;i<=5;i++){
// //             System.out.println("hello");
// //             try{
// //                 Thread.sleep(500);
// //             }
// //             catch(Exception e){};
// //         }
// //     } 
// // }
// // public class Multithreading extends Thread{

// //     public static void main(String[] args){
// //         Thread1 t = new Thread1();
// //         Thread2 m = new Thread2();
// //         t.setPriority(1);
// //         m.setPriority(Thread.MAX_PRIORITY);
// //         t.start();
// //         m.start();
// //     }
// // }









// class Thread1 extends Thread{
//    public void run(){
//         for(int i =1;i<=5;i++){
//             System.out.println("hii");
//              try{
//                 Thread.sleep(500);
//             }
//             catch(Exception e){};
//         }
//     } 
// }
// class Thread2 extends Thread{
//    public void run(){
//         for(int i =1;i<=5;i++){
//             System.out.println("hello");
//             try{
//                 Thread.sleep(500);
//             }
//             catch(Exception e){};
//         }
//     } 
// }
// public class Multithreading extends Thread{

//     public static void main(String[] args){
//         Thread1 t = new Thread1();
//         Thread2 m = new Thread2();
//             t.start();
//         m.start();
//     }
// }