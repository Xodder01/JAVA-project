import java.util.Scanner;
import java.util.ArrayList;
class Movie {
    String title;
    ArrayList<String> reviews = new ArrayList<String>();
    Movie(String t){title=t;}
    void addReview(String r){reviews.add(r);}
    ArrayList<String> getReviews(){return reviews;}
}
class P17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Movie m = new Movie(sc.nextLine());
        m.addReview(sc.nextLine());
        for (String r : m.getReviews()) System.out.println(r);
        sc.close();
    }
}
