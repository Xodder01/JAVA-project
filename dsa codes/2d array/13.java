import java.util.*;
class SparseMatrix {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt(), c=sc.nextInt();
    int a[][]=new int[r][c], count=0;
    for(int i=0;i<r;i++) for(int j=0;j<c;j++){
      a[i][j]=sc.nextInt();
      if(a[i][j]==0) count++;
    }
    int total=r*c;
    System.out.println(count>total/2?"Sparse":"Not Sparse");
  }
}
