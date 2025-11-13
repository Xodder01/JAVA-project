import java.util.*;
public class Main117{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int amount=sc.nextInt();
int[] notes={2000,500,200,100,50,20,10,5,2,1};
for(int n:notes){int cnt=amount/n; if(cnt>0) System.out.println(n+":"+cnt); amount%=n;}
}
}