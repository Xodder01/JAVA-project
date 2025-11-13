import java.util.Scanner;
class P28 {
    private int l,w;
    public void setL(int l){this.l=l;}
    public void setW(int w){this.w=w;}
    public int getL(){return l;}
    public int getW(){return w;}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P28 r = new P28();
        r.setL(sc.nextInt());
        r.setW(sc.nextInt());
        System.out.println(r.getL()+" "+r.getW());
        sc.close();
    }
}
