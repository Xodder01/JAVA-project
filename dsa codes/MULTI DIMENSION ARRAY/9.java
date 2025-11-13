import java.util.*;
class Main {
    public static void main(String[] args) {
        int[][] a = {{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<3;i++){
            int rowSum=0;
            for(int j=0;j<3;j++) rowSum+=a[i][j];
            System.out.println("Row "+(i+1)+" sum: "+rowSum);
        }
        for(int j=0;j<3;j++){
            int colSum=0;
            for(int i=0;i<3;i++) colSum+=a[i][j];
            System.out.println("Column "+(j+1)+" sum: "+colSum);
        }
    }
}