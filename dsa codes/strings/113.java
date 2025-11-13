import java.util.*;
public class Main113{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int a=sc.nextInt(),b=sc.nextInt();
int g=1;
for(int i=1;i<=Math.min(a,b);i++) if(a%i==0 && b%i==0) g=i;
int l=(a/g)*b;
System.out.println(g+" "+l);
}
}