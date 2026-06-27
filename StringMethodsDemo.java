public class StringMethodsDemo {
    public static void main(String[] args) {

        String s1 = "Java Programming";
        String s2 = "java programming";
        String s3 = "  Hello World  ";
        String s4 = "Java";
        String s5 = "Programming";
        String s6 = "banana";
        String s7 = "";
        String s8 = "Java,Python,C,C++";

        // 1. length()
        System.out.println("1. length() = " + s1.length());

        // 2. charAt()
        System.out.println("2. charAt(2) = " + s1.charAt(2));

        // 3. toUpperCase()
        System.out.println("3. toUpperCase() = " + s1.toUpperCase());

        // 4. toLowerCase()
        System.out.println("4. toLowerCase() = " + s1.toLowerCase());

        // 5. equals()
        System.out.println("5. equals() = " + s1.equals(s2));

        // 6. equalsIgnoreCase()
        System.out.println("6. equalsIgnoreCase() = " + s1.equalsIgnoreCase(s2));

        // 7. compareTo()
        System.out.println("7. compareTo() = " + s4.compareTo(s5));

        // 8. concat()
        System.out.println("8. concat() = " + s4.concat(" " + s5));

        // 9. contains()
        System.out.println("9. contains(\"Program\") = " + s1.contains("Program"));

        // 10. startsWith()
        System.out.println("10. startsWith(\"Java\") = " + s1.startsWith("Java"));

        // 11. endsWith()
        System.out.println("11. endsWith(\"ming\") = " + s1.endsWith("ming"));

        // 12. substring(beginIndex)
        System.out.println("12. substring(5) = " + s1.substring(5));

        // 13. substring(beginIndex, endIndex)
        System.out.println("13. substring(0, 4) = " + s1.substring(0, 4));

        // 14. indexOf()
        System.out.println("14. indexOf('a') = " + s1.indexOf('a'));

        // 15. lastIndexOf()
        System.out.println("15. lastIndexOf('a') = " + s6.lastIndexOf('a'));

        // 16. replace()
        System.out.println("16. replace('a','x') = " + s4.replace('a', 'x'));

        // 17. trim()
        System.out.println("17. trim() = " + s3.trim());

        // 18. isEmpty()
        System.out.println("18. isEmpty() = " + s7.isEmpty());

        // 19. split()
        System.out.println("19. split() = ");
        String[] arr = s8.split(",");
        for(String str : arr) {
            System.out.println(str);
        }

        // 20. toCharArray()
        System.out.println("20. toCharArray() = ");
        char[] ch = s4.toCharArray();
        for(char c : ch) {
            System.out.println(c);
        }

        // 21. valueOf()
        int num = 100;
        String strNum = String.valueOf(num);
        System.out.println("21. valueOf() = " + strNum);

        // 22. intern()
        String a = new String("Hello");
        String b = a.intern();
        System.out.println("22. intern() = " + b);

        // 23. matches()
        System.out.println("23. matches(\"[A-Za-z ]+\") = " + s1.matches("[A-Za-z ]+"));

        // 24. repeat()   (Java 11+)
        System.out.println("24. repeat(3) = " + "Hi ".repeat(3));

        // 25. join()
        String joined = String.join("-", "Java", "Python", "C++");
        System.out.println("25. join() = " + joined);

        // 26. compareToIgnoreCase()
        System.out.println("26. compareToIgnoreCase() = " + s1.compareToIgnoreCase(s2));

        // 27. contentEquals()
        System.out.println("27. contentEquals() = " + s4.contentEquals("Java"));

        // 28. subSequence()
        System.out.println("28. subSequence(0,4) = " + s1.subSequence(0, 4));

        // 29. codePointAt()
        System.out.println("29. codePointAt(0) = " + s4.codePointAt(0));

        // 30. codePointBefore()
        System.out.println("30. codePointBefore(1) = " + s4.codePointBefore(1));
    }
}