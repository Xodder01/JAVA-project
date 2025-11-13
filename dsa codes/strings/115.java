import java.util.*;
public class Main115{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
Integer max=null,min=null;
while(true){
String s=sc.next();
if(s.equalsIgnoreCase("exit")) break;
int v=Integer.parseInt(s);
if(max==null||v>max) max=v;
if(min==null||v<min) min=v;
}
System.out.println(max+" "+min);
}
}