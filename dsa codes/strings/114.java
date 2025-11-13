import java.util.*;
public class Main114{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
int pos=0,neg=0,zero=0;
while(true){
String s=sc.next();
if(s.equalsIgnoreCase("exit")) break;
int v=Integer.parseInt(s);
if(v>0) pos++; else if(v<0) neg++; else zero++;
}
System.out.println(pos+" "+neg+" "+zero);
}
}