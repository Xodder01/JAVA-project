import java.util.*;
class Main {
    public static void main(String[] args) {
        int[][] a = {{0,0,3},{0,0,0},{0,0,1}};
        int count=0,total=0;
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++){
                total++;
                if(a[i][j]==0) count++;
            }
        if(count>(total/2))
            System.out.println("Sparse Matrix");
        else
            System.out.println("Not Sparse Matrix");
    }
}