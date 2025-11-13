public class Main2 {
public static void main(String[] args) {
Thread even = new Thread(new Runnable(){public void run(){for(int i=2;i<=20;i+=2) System.out.println("Even: "+i);}});
Thread odd = new Thread(new Runnable(){public void run(){for(int i=1;i<=20;i+=2) System.out.println("Odd: "+i);}});
even.start();
odd.start();
try{even.join(); odd.join();}catch(Exception e){}
}
}