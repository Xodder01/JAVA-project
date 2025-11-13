class P23 {
    int roll; String name; String cls;
    P23(int r, String n, String c) { roll=r; name=n; cls=c; }
    public String toString(){ return roll+" "+name+" "+cls; }
    public static void main(String[] args) {
        P23[] s = new P23[10];
        for(int i=0;i<10;i++) s[i] = new P23(100+i, "Name"+i, "C"+((i%3)+1));
        for(P23 p : s) System.out.println(p);
    }
}
