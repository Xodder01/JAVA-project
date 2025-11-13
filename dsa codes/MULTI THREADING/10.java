public class Main10 {
public static void main(String[] args) {
Thread t1 = new Thread(new Runnable(){public void run(){System.out.println("Running "+Thread.currentThread().getName());}},"Alpha");
Thread t2 = new Thread(new Runnable(){public void run(){System.out.println("Running "+Thread.currentThread().getName());}},"Beta");
t1.setPriority(Thread.MAX_PRIORITY);
t2.setPriority(Thread.MIN_PRIORITY);
t1.start(); t2.start();
try{t1.join(); t2.join();}catch(Exception e){}
}
}