// // public class Standalone{
// //     //fibonacci series
// //     public static void main(String[] args){
// //         int n1 = 0,n2 = 1,i ,count = 10;
// //  System.out.print("fibonacci series is - "+n1+" "+n2);
// //  for( i =2;i<count;i++){
// //     int n3 = n1 + n2;
// //     System.out.print(" "+n3);
// //     n1 = n2;
// //     n2 = n3;
// //  }
// //     }
// // }




// // public class Standalone{
// //     //prime numbers
// //     public static void main(String[] args){
// //         int num = 17;
// //         int flag = 0;
// //         for(int i = 2;i< num;i++){
// //             if(num % i == 0){
// //                 System.out.println(num+" is not a prime number");
// //                 flag = 1;
// //                 break;
// //             }}
// //             if(flag == 0){
// //                 System.out.println(num+" is  prime number");
//                //             }
//         //     }
// // }

// // public class Standalone{
// //     //prime numbers
// //     public static void main(String[] args){
// //         int num = 17;
// //                for(int i = 2;i< num;i++){
// //             if(num % i == 0){
// //                 System.out.println(num+" is not a prime number");
// //                break;
// //             }
// //             else{
// //                 System.out.println(num+" is  prime number");
// //                break;
// //             }
// //             }
        
// //     }
// // }




// // import java.util.Scanner;
// // public class Standslone{
// //     public static void main(String[]args){
// //         int num,rev = 0,rem,temp;
// //         Scanner sc = new Scanner(System.in);
// //         System.out.println("enter a number: ");
// //         num = sc.nextInt();
// //         temp = num;//store original value
// //         while(num>0){
// //             rem = num % 10;//get last digit
// //             rev = rev % 10 +rem;//reverse num
// //             num = num/10;//remove last digit
// //         }
// //         if(temp == rev){
// //             System.out.println(num+" is a palindrome number");
// //         }
// //         else{
// //             System.out.println(num+" is not palindrome number");
// //         }
// //     }
// // }





// // public class Standslone{
// //     //factoril number
// //     public static void main(String[]args){
// //         int fact = 1,num = 5;
// //         for(int i= 1;i<= 5;i++){
// //             fact = fact * i;
// //         }
// //         System.out.println("factorial of "+num+"is: "+fact);
// //         }
// // }







// public class Standslone{
//     //armstrong number
//     public static void main(String[]args){
//        int num= 135,sum =0,temp,rem;
//        temp = num;//store original number
//        while(num > 0){
//         rem = num% 10;//get last digit
//         sum = sum+(rem*rem*rem);//cube of digit
//         num = num/10;//remove last digit
//        }
//        if(temp == sum){
//         System.out.println("armstrong number");
//        }
//        else{
//         System.out.println("not an armstrong number");
//        }
//     }
// }