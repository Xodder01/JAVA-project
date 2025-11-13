import java.util.*;
class SumRowCol {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt(), c=sc.nextInt();
    int a[][]=new int[r][c];
    for(int i=0;i<r;i++) for(int j=0;j<c;j++) a[i][j]=sc.nextInt();
    for(int i=0;i<r;i++){
      int rs=0; for(int j=0;j<c;j++) rs+=a[i][j];
      System.out.println("Row "+(i+1)+": "+rs);
    }
    for(int j=0;j<c;j++){
      int cs=0; for(int i=0;i<r;i++) cs+=a[i][j];
      System.out.println("Col "+(j+1)+": "+cs);
    }
  }
}
