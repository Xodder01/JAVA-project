public class Main12 {
public static void main(String[] args) {
final Object lock = new Object();
Thread waiter = new Thread(new Runnable(){public void run(){synchronized(lock){try{lock.wait(100);}catch(Exception e){} System.out.println("Wait over");}}});
Thread notifier = new Thread(new Runnable(){public void run(){synchronized(lock){lock.notifyAll(); System.out.println("Notified");}}});
waiter.start();
try{Thread.sleep(50);}catch(Exception e){}
notifier.start();
try{waiter.join(); notifier.join();}catch(Exception e){} 
System.out.println("Done");
}
}