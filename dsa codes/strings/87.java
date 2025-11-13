import java.util.*;
class Main {
  public static void main(String[] args) {
    int[] a={1,2,3,4,5};
    Scanner sc=new Scanner(System.in);
    int x=sc.nextInt(),pos=sc.nextInt();
    int[] b=new int[a.length+1];
    for(int i=0;i<pos;i++) b[i]=a[i];
    b[pos]=x;
    for(int i=pos;i<a.length;i++) b[i+1]=a[i];
    for(int i:b) System.out.print(i+" ");
  }
}