public class Main13 {
public static void main(String[] args) {
Thread t1=new Thread(new Runnable(){public void run(){for(int i=0;i<3;i++){System.out.println("T1-"+i); Thread.yield();}}});
Thread t2=new Thread(new Runnable(){public void run(){for(int i=0;i<3;i++){System.out.println("T2-"+i);}}});
t1.start(); t2.start();
try{t1.join(); t2.join();}catch(Exception e){}
System.out.println("Joined threads");
}
}