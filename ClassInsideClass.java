class Outer{
    int length = 20;
    int breadth = 40;
    class Inner{
        void area (){
            System.out.println("length is "+length);
            System.out.println("breadth is "+ breadth);
            System.out.println(" area of rectangle using class inside another class is :"+(length *breadth));
       }
    }
}
public class ClassInsideClass{
    public static void main( String[] args){
        Outer out = new Outer();//simple method to call outer class constructor
        Outer.Inner in = out.new Inner();//inner class call using outer class and inner class object created using outer class object
        in.area();
    }
}