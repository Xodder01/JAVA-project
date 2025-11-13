import java.util.*;
public class Main {
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  double p=sc.nextDouble();
  double r=sc.nextDouble();
  double n=sc.nextDouble();
  double t=sc.nextDouble();
  double amount=p*Math.pow(1 + (r/(100.0*n)), n*t);
  System.out.println(amount - p);
 }
}