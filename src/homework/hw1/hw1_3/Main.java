package homework.hw1.hw1_3;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Kobzar", "Taras Shevchenko", 1840, 114, "Poetry", 350.0);
        System.out.println(book);
        book.setPrice(299.99);
        System.out.println("New price: " + book.getPrice());
    }
}
