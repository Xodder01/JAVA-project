import java.util.*;
public class Main122{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
String s=sc.nextLine();
String[] parts=s.trim().split("\\s+");
int cnt = (s.trim().isEmpty()?0:parts.length);
System.out.println(cnt);
}
}