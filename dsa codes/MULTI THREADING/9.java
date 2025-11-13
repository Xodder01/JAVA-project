class MyThread extends Thread{
public MyThread(String name){super(name);}
public void run(){for(int i=0;i<3;i++) System.out.println(getName()+" ThreadClass count "+i);}
}
public class Main9 {
public static void main(String[] args) {
MyThread t1=new MyThread("T1");
MyThread t2=new MyThread("T2");
t1.start(); t2.start();
try{t1.join(); t2.join();}catch(Exception e){}
}
}