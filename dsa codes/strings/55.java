import java.util.*;
public class Main55{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int d=sc.nextInt();
String[] names={"","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
if(d>=1&&d<=7) System.out.println(names[d]);
else System.out.println("Invalid");
}
}