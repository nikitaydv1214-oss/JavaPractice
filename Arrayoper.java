import java.util.Scanner;
public class Arrayoper{
    public static void  main(String args []){
    Scanner sc = new Scanner(System.in);
    System.out.println("Name = Nikita Yadav; Rollno = 240010130094");
  System.out.println("Enter size of array: ");
  int size = sc.nextInt();
  int []arr = new int[size];// array size input
  System.out.println("Enter "+size+" elements: ");
  for(int i =0;i< size;i++){
     arr[i] = sc.nextInt();
  }
   System.out.println("\n--- MENU ---"); 
  System.out.println("1. Display Array"); 
  System.out.println("2. Sum of Elements") ;
  System.out.println("3. Find Maximum"); 
  System.out.println("4. Find Minimum"); 
  System.out.println("5. Search Element"); 
  System.out.println("6. Exit");

  while(true){
    System.out.println("Enter your choice");
    int choice = sc.nextInt();
    switch(choice){
      case 1:
        System.out.println("traversing an array: ");
        for(int i = 0;i < size;i++){
          System.out.print(arr[i]+" ");
        }
        System.out.println();
        break;

        case 2:
                    int sum = 0;
          for(int i =0;i< size;i++){
            sum += arr[i];
          }
          System.out.println("Sum of elements of array is "+sum);
        System.out.println();
        break;//otherwise next case will run
      
        case 3:
          int max = arr[0];
          for(int i =0;i< size;i++){
            if(arr[i]> max){
              max = arr[i];
            }
          }
          System.out.println("maximun element of array is: "+max);
          System.out.println();
          break;

          case 4:
            int min = arr[0];
            for(int i =0;i<size;i++){
           if(arr[i]< min){
              min = arr[i];
            }
          }
          System.out.println("minimum element of array is: "+min);
          System.out.println();
          break;

          case 5:
             System.out.print("Enter element to search: "); 
                    int element= sc.nextInt(); 
                    boolean found = false; 
                    for(int i = 0; i < size; i++) { 
                        if(arr[i] == element) { 
                            System.out.println("Element found at index: " + i); 
                            System.out.println(); 
                            found = true; 
                            System.out.println();
                            break; } 
                     } 
                    if(!found) { 
                        System.out.println("Element not found"); 
                        System.out.println(); 
                    } 
                                        break;
               case 6: 
                    System.out.println("Exiting..."); 
                    sc.close(); 
                    return; 
                
             default: 
                    System.out.println("Invalid choice!"); 
                    System.out.println();
      }
  }
   }}