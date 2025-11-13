import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;
class P15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> songs = new ArrayList<String>();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i=0;i<n;i++) songs.add(sc.nextLine());
        Random r = new Random(1);
        System.out.println(songs.get(r.nextInt(songs.size())));
        sc.close();
    }
}
