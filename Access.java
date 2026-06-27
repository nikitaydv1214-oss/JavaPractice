class Mythread extends Thread{
    public void run(){//defines thraed task insid eit
        for(int i =1;i<=5;i++){
            System.out.println(i);
        }}
    }
    class Mythread1 extends Thread{
    public void run(){//defines thraed task insid eit
        for(int i =1;i<=5;i++){
            System.out.println("im");
        }
    }}
    public class Access{
        public static void main(String[] args){
                Mythread t = new Mythread();
                 Mythread1 t1 = new Mythread1();
                 t.setPriority(10);
                 t1.setPriority(1);
                t.start();//exceution os thread
                
                t1.start();
        }
    }
