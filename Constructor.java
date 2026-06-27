class Student {
    int id;
    String name;

    // 1. Default Constructor
    Student() {
        id = 0;
        name = "Unknown";
    }

    // 2. Parameterized Constructor
    Student(int i, String n) {
        id = i;
        name = n;
    }

    // 3. Copy Constructor/.....not builtin like c++...we can user defined copy
    Student(Student s) {
        id = s.id;
        name = s.name;
    }

    // Method to display data
    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

public class Constructor {
    public static void main(String[] args) {

        // Calling Default Constructor
        Student s1 = new Student();
        s1.display();

        // Calling Parameterized Constructor
        Student s2 = new Student(101, "Rahul");
        s2.display();

        // Calling Copy Constructor
        Student s3 = new Student(s2);
        s3.display();
    }
}