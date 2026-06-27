class Pattern{
    public static void main(String args[]){
        int n = 5;
        System.out.println("Name = Nikita Yadav\n Rollno = 240010130094");
        //right angle star pattern
        // for(int i =0;i<n;i++){
        //     for(int j =0;j<i;j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        //       }
              //inverted right triangle pattern//print because java ha nothing to print on left ....till we not give spaces here
            //   for(int i =0;i<n;i++){
            //     for(int j =i;j<n;j++){
            //         System.out.print("* ");
            // }
            // System.out.println();
            //                 }


            // for(int i =0;i<n;i++){
            //     for(int j =0;j<i;j++){
            //         System.out.print("  ");}//use 2 spaces
            //         for(int j = i;j<n;j++){
            //             System.out.print("* ");
            //         }
            // System.out.println();
            //                 }

//inverted right triangle
            // for(int i = n; i >= 1; i--) { 
            //     for(int j = 1; j <= i; j++) { 
            //     System.out.print("*"); 

            // } System.out.println(); }

            
            //NUMBER PATTERN 
    
        // for(int i = 1; i <= n; i++) { 
        //     for(int j = 1; j <= i; j++) { 
        //         System.out.print(j);  } 
        //     System.out.println();  }  
        
    
    
// PYRAMID PATTERN 

        // for(int i = 1; i <= n; i++) { 
        //     for(int j = 1; j <= n - i; j++) { 
        //         System.out.print(" "); } 
        //       for(int j = 1; j <= (2*i - 1); j++) { 
        //            System.out.print("*"); } 
        //     System.out.println();  }  


        //FLOYD’S TRIANGLE 
        // int num =1;
        // for(int i = 0;i<n;i++){
        //     for(int j = 0;j<i;j++){
        //         System.out.print(num+" ");
        //         num++;
        //     }
        //   System.out.println();
        // }


        //LEFT TRIANGLE REVERSE SIDE 
        // for(int i =0;i<n;i++){
        //     for(int j = 0;j<n-i;j++){
        //         System.out.print("  ");
        //     }
        //     for(int j =0;j<i;j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


       // VII. INVERTED PYRAMID
    //    for(int i = n;i>=0;i--){
    //     for(int j =0;j<n-i;j++){//in 5th row their is four space
    //         System.out.print("  ");
    //     }
    //     for(int j =0;j< 2*i-1;j++){//in 5th row there is 1 star
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    //    }




   // VIII. DIAMOND PATTERN
//    for(int i =0;i<n;i++){
//     for(int j =0;j<n-i;j++){
//         System.out.print("  ");
//     }
//     for(int j =0;j< (2*i-1);j++){
//         System.out.print("* ");
//     }
//     System.out.println();
//    }
//    for(int i =n;i>0;i--){
//     for(int j= 0;j<n-i;j++){
//         System.out.print("  ");
//     }
//     for(int j =0;j<(2*i-1);j++){
//         System.out.print("* ");
//     }
//     System.out.println();
//    }


// ALPHABET PATTERN 
// char ch ='A';
// for(int i =0;i<n;i++){
//     for(int j =0;j<=i;j++){
//         System.out.print(ch);
//         ch++;
//     }
//     System.out.println();
// }



//X. REVERSE NUMBER PATTERN
for(int i =0;i<n;i++){
    for(int j =i;j>=1;j--){
        System.out.print(j);
    }
    System.out.println();
}
         }  }  

              
