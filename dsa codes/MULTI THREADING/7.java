public class Main7 {
public static void main(String[] args) {
BankAccount acc = new BankAccount(1000);
Thread d = new Thread(new Runnable(){public void run(){for(int i=0;i<5;i++) acc.deposit(100);}});
Thread w = new Thread(new Runnable(){public void run(){for(int i=0;i<5;i++) acc.withdraw(50);}});
d.start(); w.start();
try{d.join(); w.join();}catch(Exception e){}
System.out.println("Final Balance: "+acc.getBalance());
}
}
class BankAccount{
private int balance;
BankAccount(int b){balance=b;}
public synchronized void deposit(int a){balance+=a;}
public synchronized void withdraw(int a){balance-=a;}
public int getBalance(){return balance;}
}