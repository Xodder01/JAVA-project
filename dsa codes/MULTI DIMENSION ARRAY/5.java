class Main {
    public static void main(String[] args) {
        int[][] a = {{1,2,3},{4,5,6}};
        int[][] b = {{1,2,3},{4,5,6}};
        boolean equal = true;
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                if(a[i][j]!=b[i][j]) equal=false;
            }
        }
        System.out.println(equal ? "Matrices are Equal" : "Matrices are Not Equal");
    }
}