import java.util.*;
public class Main59{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
char c=sc.next().charAt(0);
String v="aeiouAEIOU";
System.out.println(v.indexOf(c)!=-1?"Vowel":"Consonant"); 
}
}