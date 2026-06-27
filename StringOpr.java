import java.util.Scanner; 
class StringOpr{ 
    public static void main(String args[]) { 
        System.out.println("Name = Nikita Yadav; Rollno = 240010130094");
        String s1 ="   hello   ";
        char ch[]={'s','t','r','i','n','g'};
        String s2= new String(ch);//convert caharacter array to sjavactring
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter a string: "); 
        String str = sc.nextLine();
        String s3 ="STRING";
                 System.out.println();
System.out.println("length of string :"+s1.length());//return number of character in string
System.out.println("char at index: "+s1.charAt(4));//return number of character in string
System.out.println("convert into uppercase "+s2.toUpperCase());
System.out.println("convert into lowercase "+s2.toLowerCase());
System.out.println("check equal or not "+s2.equals(s3));//return true if equal
System.out.println("check equal or not "+s2.equalsIgnoreCase(s3));//return true if equal but ignore case
System.out.println("compare alphabetically: "+s2.compareTo(s3));
System.out.println("join two string "+s1.concat(s2));
System.out.println("check if contain : "+s2.contains("i"));//only string in bracket
System.out.println("check if contain : "+s2.contains("rin"));
System.out.println("check if contain : "+s2.contains(s1));
System.out.println("check start condition : "+s2.startsWith("s"));//only string in bracket
System.out.println("check start condition : "+s2.endsWith("ng"));//only string in bracket
System.out.println("gives some part of string: "+s2.substring(2));//print from index 2
System.out.println("gives some part of string: "+s2.substring(2,4));//print from index 2 to 4
System.out.println("gives indexof string: "+s2.indexOf('n'));//print index
System.out.println("gives indexof string: "+s1.indexOf('l',6));//print index after 5 index...index of l
System.out.println("gives indexof string: "+s2.indexOf("in"));//print index
System.out.println("gives last indexof string: "+s1.lastIndexOf('l'));//print index of last l in string
System.out.println("replace char of string: "+s2.replace('n','a'));//print index
System.out.println("replace part of string: "+s2.replace("ng","in"));//print index
System.out.println("remove space from beg and end:  "+s1.trim());//print without space
System.out.println("check is empty : "+s1.isEmpty());//return true if empty
System.out.println("convert to character array:  "+str.toCharArray());
char ch1[]= str.toCharArray();
//reverse but best method is using stringbuilderclass
// stringBuilder sb = new stringBuilder("java");
// System.out.println(sb.reverse());//prints avaj
String rev ="";
for(int i = str.length()-1;i>=0;i--){
    rev +=str.charAt(i);
}
 System.out.println("reverse the string "+rev);//print without space
    }}
