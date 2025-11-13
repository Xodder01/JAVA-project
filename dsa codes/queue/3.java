import java.io.*;
class Main {
    static void readFile(String filename) throws FileNotFoundException {
        FileReader fr = new FileReader(filename);
    }
    public static void main(String[] args) {
        try {
            readFile("nofile.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}