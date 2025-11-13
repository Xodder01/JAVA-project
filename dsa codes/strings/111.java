import java.util.*;
public class Main111{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int evenSum=0,oddSum=0;
for(int i=0;i<n;i++){int v=sc.nextInt(); if(v%2==0) evenSum+=v; else oddSum+=v;}
System.out.println(evenSum+" "+oddSum);
}
}