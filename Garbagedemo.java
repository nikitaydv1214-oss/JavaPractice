 class Hello{
     public void show(){
         System.out.println("object usage");
     }

     public static void main(String []  args){
         Hello h = new Hello();//object created
         h.show();//object usage
         h = null;//object unreachable
         System.gc();//requesting JVM to run garbage collector
         
         System.out.println("object destroyed");//object destroyed
         
         }
 }