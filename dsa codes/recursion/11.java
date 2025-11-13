import java.util.*;
public class Main {
    static boolean consecutive(int a,int b,int c){
        int[] arr={a,b,c};
        java.util.Arrays.sort(arr);
        return arr[1]-arr[0]==1 && arr[2]-arr[1]==1;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
        System.out.println(consecutive(a,b,c));
    }
}