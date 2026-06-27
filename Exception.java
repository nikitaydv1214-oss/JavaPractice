// public class Exception {
//     public static void main(String[] args) {
// System.out.println("Name = Nikita Yadav;ROLLNO = 240010130094");

//         int a = 10, b = 0;

//         try {
//             // Code that may cause exception
//             int result = a / b;
//             System.out.println("Result = " + result);
//         }

//         catch (ArithmeticException e) {
//             // Handling exception
//             System.out.println("Exception caught: Division by zero is not allowed");
//         }

//         finally {
//             // Always executes
//             System.out.println("Finally block executed");
//         }

//         System.out.println("Program continues...");
//     }
// }



// Creating a thread by extending Thread class
class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread running: " + i);
            try {
                Thread.sleep(500); // pause for 0.5 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Main class
public class Exception {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();  // start first thread
        t2.start();  // start second thread
    }
}