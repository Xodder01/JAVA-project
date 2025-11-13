public class Main11 {
public static int counter=0;
public static synchronized void increment(){counter++;}
public static void main(String[] args) {
Thread t1=new Thread(new Runnable(){public void run(){for(int i=0;i<1000;i++) increment();}});
Thread t2=new Thread(new Runnable(){public void run(){for(int i=0;i<1000;i++) increment();}});
t1.start(); t2.start();
try{t1.join(); t2.join();}catch(Exception e){}
System.out.println("Counter: "+counter);
}
}