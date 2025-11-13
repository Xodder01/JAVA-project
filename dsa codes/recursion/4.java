import java.util.*;
public class Main {
    static int countWords(String s){
        String[] w=s.trim().split("\\s+");
        return w.length;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(countWords(s));
    }
}