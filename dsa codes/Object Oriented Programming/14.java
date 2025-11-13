import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
class P14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<String>();
        ArrayList<String> teachers = new ArrayList<String>();
        HashMap<String, List<String>> classes = new HashMap<String, List<String>>();
        students.add(sc.nextLine());
        teachers.add(sc.nextLine());
        classes.put(sc.nextLine(), new ArrayList<String>());
        System.out.println(students.size() + " " + teachers.size() + " " + classes.keySet());
        sc.close();
    }
}
