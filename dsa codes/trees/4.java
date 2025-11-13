import java.util.*;

interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double calculateInterest();
    void viewBalance();
}

class SavingsAccount implements Account {
    double balance;
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        if (balance - amount >= 100) balance -= amount;
        else System.out.println("Insufficient balance!");
    }
    public double calculateInterest() {
        return balance * 0.04;
    }
    public void viewBalance() {
        System.out.println("Savings Account Balance: " + balance);
    }
}

class CurrentAccount implements Account {
    double balance;
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        balance -= amount;
    }
    public double calculateInterest() {
        return balance * 0.02;
    }
    public void viewBalance() {
        System.out.println("Current Account Balance: " + balance);
    }
}

class Bank {
    List<Account> accounts = new ArrayList<>();
    void addAccount(Account acc) {
        accounts.add(acc);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Bank bank = new Bank();
        SavingsAccount s = new SavingsAccount();
        CurrentAccount c = new CurrentAccount();

        s.deposit(1000);
        c.deposit(2000);
        s.withdraw(200);
        c.withdraw(500);

        bank.addAccount(s);
        bank.addAccount(c);

        s.viewBalance();
        c.viewBalance();
    }
}
