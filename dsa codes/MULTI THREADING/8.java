public class Main8 {
public static void main(String[] args) {
Runnable r = new Runnable(){public void run(){for(int i=0;i<3;i++) System.out.println(Thread.currentThread().getName()+" Runnable count "+i);}};
Thread t1=new Thread(r,"R-1");
Thread t2=new Thread(r,"R-2");
t1.start(); t2.start();
try{t1.join(); t2.join();}catch(Exception e){}
}
}