public class Methodoverloading{
     static int add(int a,int b,int c ){
        return (a+b+c);
    }
     static void add (float a, float b){
        System.out.println(a+b);
    }
    public static void main(String[]args){
        System.out.println(Methodoverloading.add(2,3,4));
        add(9.2f,8.9f);
    }
}