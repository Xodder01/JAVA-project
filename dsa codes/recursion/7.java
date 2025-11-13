import java.util.*;
public class Main {
    static boolean validPassword(String s){
        if(s.length()<8) return false;
        boolean letter=false,digit=false;
        for(char c:s.toCharArray()){
            if(Character.isLetter(c)) letter=true;
            if(Character.isDigit(c)) digit=true;
        }
        return letter && digit;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(validPassword(s));
    }
}