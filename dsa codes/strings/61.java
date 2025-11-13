import java.util.*;
public class Main61{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int sum=0;int count=0;int num=1;
while(count<n){System.out.println(num);sum+=num;num+=2;count++;}
System.out.println("Sum="+sum);
}
}