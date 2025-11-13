public class Main4 {
public static void main(String[] args) {
int[][] a = {{1,2,3},{4,5,6},{7,8,9}};
int[][] b = {{9,8,7},{6,5,4},{3,2,1}};
int[][] res = new int[3][3];
Thread[] workers = new Thread[3];
for(int i=0;i<3;i++){
final int row=i;
workers[i]= new Thread(new Runnable(){public void run(){for(int j=0;j<3;j++){int sum=0;for(int k=0;k<3;k++) sum+=a[row][k]*b[k][j];res[row][j]=sum;}}});
workers[i].start();
}
for(Thread t:workers) try{t.join();}catch(Exception e){}
for(int i=0;i<3;i++){for(int j=0;j<3;j++) System.out.print(res[i][j]+" "); System.out.println();}
}
}