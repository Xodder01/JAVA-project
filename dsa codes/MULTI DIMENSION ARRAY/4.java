class Main {
    public static void main(String[] args) {
        int[][] a = {{5,6,7},{8,9,10}};
        int[][] b = {{1,2,3},{4,5,6}};
        int[][] diff = new int[2][3];
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                diff[i][j]=a[i][j]-b[i][j];
            }
        }
        System.out.println("Difference of Matrices:");
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                System.out.print(diff[i][j]+" ");
            }
            System.out.println();
        }
    }
}