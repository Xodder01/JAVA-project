import java.util.*;
class NoVowelException extends Exception {
    NoVowelException(String msg) { super(msg); }
}
class Main {
    static void checkVowels(String str) throws NoVowelException {
        if (!str.matches(".*[AEIOUaeiou].*")) throw new NoVowelException("No vowels found");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        try {
            checkVowels(str);
            System.out.println("String contains vowels");
        } catch (NoVowelException e) {
            System.out.println(e.getMessage());
        }
    }
}