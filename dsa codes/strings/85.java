import java.util.*;
class Main {
  public static void main(String[] args) {
    int[] a={1,2,3,4,5};
    Scanner sc=new Scanner(System.in);
    int x=sc.nextInt();
    boolean f=false;
    for(int i:a) if(i==x) f=true;
    System.out.println(f);
  }
}