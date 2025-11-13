import java.util.*;
class Main {
  public static void main(String[] args) {
    int[] a = {10,20,30,40};
    Scanner sc = new Scanner(System.in);
    int x = sc.nextInt();
    for(int i=0;i<a.length;i++)
      if(a[i]==x) System.out.println(i);
  }
}