import java.util.*;
public class Main {
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  double r=sc.nextDouble();
  double vol=(4.0/3.0)*Math.PI*r*r*r;
  System.out.println(vol);
 }
}