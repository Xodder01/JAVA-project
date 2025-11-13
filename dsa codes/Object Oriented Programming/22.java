class P22 {
    int x;
    P22(int x) { this.x = x; }
    P22(P22 o) { this.x = o.x; }
    public static void main(String[] args) {
        P22 a = new P22(7);
        P22 b = new P22(a);
        System.out.println(b.x);
    }
}
