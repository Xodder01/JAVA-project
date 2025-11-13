import java.util.*;
class OddEvenFreq {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt(), c=sc.nextInt(), odd=0, even=0;
    int a[][]=new int[r][c];
    for(int i=0;i<r;i++) for(int j=0;j<c;j++){
      a[i][j]=sc.nextInt();
      if(a[i][j]%2==0) even++; else odd++;
    }
    System.out.println("Even: "+even+" Odd: "+odd);
  }
}
