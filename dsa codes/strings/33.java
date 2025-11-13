import java.util.*;
public class Main {
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  double baseArea=sc.nextDouble();
  double basePerimeter=sc.nextDouble();
  double height=sc.nextDouble();
  double totalArea=2*baseArea + basePerimeter*height;
  System.out.println(totalArea);
 }
}