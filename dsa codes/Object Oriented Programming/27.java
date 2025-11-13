import java.util.Scanner;
class P27 {
    private String accountNumber;
    private double balance;
    public void setAccountNumber(String a){accountNumber=a;}
    public String getAccountNumber(){return accountNumber;}
    public void setBalance(double b){balance=b;}
    public double getBalance(){return balance;}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P27 b = new P27();
        b.setAccountNumber(sc.nextLine());
        b.setBalance(sc.nextDouble());
        System.out.println(b.getAccountNumber()+" "+b.getBalance());
        sc.close();
    }
}
