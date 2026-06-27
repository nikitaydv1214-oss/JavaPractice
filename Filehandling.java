// // // import java.io.*;
// // // public class Filehandling{
// // //     public static void main(String [] args) throws IOException{
// // //        try{
// // //          File f = new File("demo.txt");
// // //         if(f.createNewFile()){
// // //             System.out.println("file craeeted");
// // //         }
// // //         else
// // //             System.out.println("file already exists");
// // //     }
// // //     catch(Exception e){
// // //         System.out.println(e);
// // //         }    }
// // // }


// // import java.io.*;
// // public class Filehandling{
// //     public static void main(String [] args) throws IOException{
       
// //          File f = new File("My folder");
// //         if(f.mkdir()){
// //             System.out.println("folder craeeted");
// //         }
// //         else
// //             System.out.println("folder already exists");
// //     }
// //    }


// import java.io.*;
// public class Filehandling{
//     public static void main(String [] args) throws IOException{
      
//          File f = new File("demo.txt");
//        System.out.println("Name ="+f.getName());
//        System.out.println("Path ="+f.getPath());
//        System.out.println("Length ="+f.length());
//        System.out.println("Can Read "+f.canRead());
//     }}


import java.io.*;
 class Filehandling{
    public static void main(String [] args) {
       try{
         RandomAccessFile rf = new RandomAccessFile("demo.txt","rw");
        rf.writeBytes("hello");
        rf.seek(0);
        System.out.println((char)rf.read());
        rf.close();
    }
    catch(Exception e){
        System.out.println(e);
        }    }
}

