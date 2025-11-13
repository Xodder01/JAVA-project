import java.util.Scanner;
abstract class Bank {
    protected double balance;
    Bank(double b) { this.balance = b; }
    abstract void deposit(double a);
    abstract void withdraw(double a);
    double getBalance() { return balance; }
}
class Savings extends Bank {
    Savings(double b) { super(b); }
    void deposit(double a) { balance += a; }
    void withdraw(double a) { if (balance - a < 0) System.out.println("Insufficient"); else balance -= a; }
}
class Current extends Bank {
    Current(double b) { super(b); }
    void deposit(double a) { balance += a; }
    void withdraw(double a) { balance -= a; }
}
public class Main17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bal = sc.nextDouble();
        double dep = sc.nextDouble();
        double w = sc.nextDouble();
        Savings s = new Savings(bal);
        s.deposit(dep);
        s.withdraw(w);
        System.out.println(s.getBalance());
        Current c = new Current(bal);
        c.deposit(dep);
        c.withdraw(w);
        System.out.println(c.getBalance());
    }
}
