import java.util.*;
public class Main {
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  char c=sc.next().charAt(0);
  char ch=Character.toLowerCase(c);
  if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') System.out.println("Vowel");
  else System.out.println("Consonant");
 }
}