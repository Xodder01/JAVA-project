import java.util.*;
public class Main {
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  double l=sc.nextDouble();
  double w=sc.nextDouble();
  double h=sc.nextDouble();
  System.out.println(2*(l*w + l*h + w*h));
 }
}