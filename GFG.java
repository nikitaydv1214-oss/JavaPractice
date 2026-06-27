public class GFG{
    static String employee_name;
    static float employee_salary;

    static void set(String n,float p){
        employee_name = n;
        employee_salary = p;
    }
    static void get(){
        System.out.println("emplloyee_name ="+employee_name);
        System.out.println("employee_salary ="+employee_salary);

    }
    public static void main(String args[]){
        GFG.set("riya",10000.f);
        GFG.get();
    }
}