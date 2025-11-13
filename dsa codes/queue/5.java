import java.io.*;
class EmptyFileException extends Exception {
    EmptyFileException(String msg) { super(msg); }
}
class Main {
    static void readFile(String file) throws Exception {
        File f = new File(file);
        if (f.length() == 0) throw new EmptyFileException("File is empty");
    }
    public static void main(String[] args) {
        try {
            readFile("empty.txt");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}