import java.util.*;
public class Main {
    static boolean allVowels(String s){
        for(char c:s.toLowerCase().toCharArray())
            if("aeiou".indexOf(c)==-1) return false;
        return true;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(allVowels(s));
    }
}