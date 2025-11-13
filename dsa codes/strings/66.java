import java.util.*;
public class Main66{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
if(a<b && b<c) System.out.println("Increasing");
else if(a>b && b>c) System.out.println("Decreasing");
else System.out.println("Neither");
}
}