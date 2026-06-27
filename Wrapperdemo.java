public class Wrapperdemo{
    public static void main(String [] args){
        int a = 10;//priimitive data type
        Integer obj = Integer.valueOf(a);//unboxing...converting primitive data type into erapper class object
        int b = obj.intValue();//boxing...converting wrapper class object into primitive data type
        String s = "20";
        int c = Integer.parseInt(s);//converting string into primitive data type
        int d = Integer.valueOf(s);//converting string into wrapper class object
        String e = Integer.toString(c);//converting primitive data type into string
        String f = obj.toString();//converting wrapper class object into string

System.out.println(a);
System.out.println(obj);
System.out.println(b);
    System.out.println(c);
    System.out.println(d);
    System.out.println(e);
    System.out.println(f);}}