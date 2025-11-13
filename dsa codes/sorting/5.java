import java.util.Scanner;
class BankAccount {
    protected double balance;
    BankAccount(double b) { this.balance = b; }
    void deposit(double a) { balance += a; }
    void withdraw(double a) { balance -= a; }
    double getBalance() { return balance; }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(double b) { super(b); }
    void withdraw(double a) {
        if (balance - a < 100) {
            System.out.println("Withdrawal denied");
        } else {
            balance -= a;
            System.out.println("Withdrawal successful");
        }
    }
}
public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bal = sc.nextDouble();
        double amt = sc.nextDouble();
        SavingsAccount s = new SavingsAccount(bal);
        s.withdraw(amt);
        System.out.println(s.getBalance());
    }
}
