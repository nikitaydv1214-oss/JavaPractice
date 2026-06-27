// class Constructor{
//     int a ;
// int b ;
//     Constructor(){
//         a = 2;
//         b = 2;
//         System.out.println("a="+a+" b="+b);
//     }
//     Constructor(int x,int y){
//         a = x;
//         b = y;
//         int c = a+ b;
//         System.out.println("the sum is"+a + b +" = "+ c);
//     }
// }
// class For{
//     public static void main(String [] args){
//         Constructor obj1 = new Constructor();
//         Constructor obj2 = new Constructor(2,3);
//     }
// }





class Constructor{
    static int d =7;
    int a ;
int b ;
    void sound(){
        a = 2;
        b = 2;
        System.out.println("a="+a+" b="+b);
    }
    static int sleep(int x,int y){
                int c = x+ y;
                return c;
           }
}
class For{
    public static void main(String [] args){
        int x = 3   ;
        int y  =6;

        Constructor obj1 = new Constructor();
     obj1.sound();
     System.out.println(obj1.d);
     System.out.println("sum is"+Constructor.sleep(9,7));///direct call by class name
        }
}