import java.util.*;
public class Main137{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
String s=sc.next();
int res=0;
int[] vals={1000,900,500,400,100,90,50,40,10,9,5,4,1};
String[] rom={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
for(int i=0;i<vals.length;i++) while(s.startsWith(rom[i])){res+=vals[i]; s=s.substring(rom[i].length());}
System.out.println(res);
}
}