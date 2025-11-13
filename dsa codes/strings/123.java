import java.util.*;
public class Main123{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
String s=sc.nextLine().toLowerCase();
int cnt=0;
for(char c:s.toCharArray()) if("aeiou".indexOf(c)!=-1) cnt++;
System.out.println(cnt);
}
}