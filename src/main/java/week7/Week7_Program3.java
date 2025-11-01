package week7;

interface Printable {
    void print();
}

interface Showable {
    void show();
}

// Multiple inheritance using interfaces
class Document implements Printable, Showable {
    public void print() {
        System.out.println("Printing document...");
    }

    public void show() {
        System.out.println("Showing document preview...");
    }
}

public class Week7_Program3 {
    public static void main(String[] args) {
        Document doc = new Document();
        doc.print();
        doc.show();
    }
}
