interface Searchable {
    void search(String keyword);
}

class Document implements Searchable {
    String text = "This is a sample document about Java programming.";
    public void search(String keyword) {
        if (text.contains(keyword)) System.out.println("Keyword found in Document.");
        else System.out.println("Keyword not found in Document.");
    }
}

class WebPage implements Searchable {
    String content = "Welcome to the Java tutorial page.";
    public void search(String keyword) {
        if (content.contains(keyword)) System.out.println("Keyword found on WebPage.");
        else System.out.println("Keyword not found on WebPage.");
    }
}

public class Main9 {
    public static void main(String[] args) {
        Searchable d = new Document();
        Searchable w = new WebPage();
        d.search("Java");
        w.search("Python");
    }
}
