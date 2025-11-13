import java.util.*;
public class Main {
    static void printChars(char a,char b){
        for(char c=a;c<=b;c++) System.out.print(c+" ");
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char a=sc.next().charAt(0),b=sc.next().charAt(0);
        printChars(a,b);
    }
}