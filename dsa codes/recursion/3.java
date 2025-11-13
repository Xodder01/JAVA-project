import java.util.*;
public class Main {
    static void middleChar(String s){
        int l=s.length();
        if(l%2==0) System.out.println(s.charAt(l/2-1)+""+s.charAt(l/2));
        else System.out.println(s.charAt(l/2));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        middleChar(s);
    }
}