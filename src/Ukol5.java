import java.util.Comparator;
import java.util.List;

public class Ukol5 {
    public static void main(String[] args) {
        uloha5();
    }

    static class Book {
        private final String title;
        private final int pages;

        public Book(String title, int pages) {
            this.title = title;
            this.pages = pages;
        }

        public String getTitle() {
            return title;
        }

        public int getPages() {
            return pages;
        }
    }

    public static void uloha5() {
        System.out.println("=== ÚLOHA 5: Knihy v knihovně ===");
        List<Book> books = List.of(
                new Book("Java základy", 300),
                new Book("Stream API", 180),
                new Book("Algoritmy", 450),
                new Book("Testování", 220)
        );

        System.out.println("(a) Knihy nad 200 stran (sestupně):");
        books.stream()
                .filter(book -> book.getPages() > 200)
                .sorted(Comparator.comparingInt(Book::getPages).reversed())
                .map(Book::getTitle)
                .forEach(title -> System.out.println("  - " + title));

        double avgPages = books.stream()
                .mapToInt(Book::getPages)
                .average()
                .orElse(0.0);
        System.out.printf("(b) Průměrný počet stran: %.2f%n%n", avgPages);
    }
}
