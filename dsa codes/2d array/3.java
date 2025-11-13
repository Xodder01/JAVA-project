import java.util.*;
class MultiplyMatrix {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int r1=sc.nextInt(), c1=sc.nextInt(), r2=sc.nextInt(), c2=sc.nextInt();
    if(c1!=r2){System.out.println("Can't multiply"); return;}
    int a[][]=new int[r1][c1], b[][]=new int[r2][c2], m[][]=new int[r1][c2];
    for(int i=0;i<r1;i++) for(int j=0;j<c1;j++) a[i][j]=sc.nextInt();
    for(int i=0;i<r2;i++) for(int j=0;j<c2;j++) b[i][j]=sc.nextInt();
    for(int i=0;i<r1;i++)
      for(int j=0;j<c2;j++)
        for(int k=0;k<c1;k++)
          m[i][j]+=a[i][k]*b[k][j];
    for(int i=0;i<r1;i++){
      for(int j=0;j<c2;j++) System.out.print(m[i][j]+" ");
      System.out.println();
    }
  }
}
