package stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class BookListStreamMain {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<Book>();
        books.add(new Book("JAVA", 55000, "아이콘", false));
        books.add(new Book("CSS", 30000, "한빛미디어", true));
        books.add(new Book("REACT", 67000, "정보문화사", true));
        books.add(new Book("SPRING BOOT", 45000, "제이펍", false));
        for (Book book : books) {
            if (book.isEbook()) {
                System.out.println(book);
            }
        }
        /*
         * Predicate<Book> predicate = new Predicate<Book>() {
         * 
         * @Override
         * public boolean test(Book book) {
         * return book.isEbook();
         * }
         * };
         */
        System.out.println("------------forEach-------------------");
        books.stream().forEach((book) -> System.out.println(book));

        System.out.println("----------filter--> forEach---------------------");
        books.stream().filter(book -> book.isEbook()).forEach(book -> System.out.println(book));
        System.out.println("----------filter--> toList---------------------");
        List<Book> ebooks = books.stream().filter(book -> book.isEbook()).toList();
        ebooks.stream().forEach(book -> System.out.println(book));
        System.out.println("----------filter--> mapXX -->forEach ---------------------");
        books.stream()
                .filter(book -> book.getPrice() > 40000)
                .mapToInt(book -> book.getPrice())
                .forEach(price -> System.out.println(price));
        System.out.println("----------filter--> mapToInt -->average ---------------------");
        double avgEBookPrice = books.stream()
                .filter(book -> book.isEbook())
                .mapToInt(book -> book.getPrice())
                .average() // OptionalDouble
                .getAsDouble();
        System.out.println("avgEBookPrice:" + avgEBookPrice);
        System.out.println("----------> mapToInt -->average ---------------------");
        double avgBookPrice = books.stream().mapToInt(book -> book.getPrice()).average().getAsDouble();
        System.out.println("avgBookPrice:" + avgBookPrice);
        System.out.println("----------> sorted(Comparable) -->toList ---------------------");
        List<Book> sortedBooks1 = books.stream().sorted().toList();
        sortedBooks1.stream().forEach(book -> System.out.println(book));
        sortedBooks1.stream().forEach(System.out::println);
        System.out.println("----------> sorted(Comparator) -->toList ---------------------");
        Comparator<Book> comparator = new Comparator<Book>() {
            @Override
            public int compare(Book b1, Book b2) {
                return b1.getPrice() - b2.getPrice();
            }
        };

        List<Book> sortedBooks2 = books.stream()
                .sorted(comparator)

                .toList();
        sortedBooks2.stream().forEach(System.out::println);

        System.out.println("-----------------------------");
        List<Book> sortedBooks3 = books.stream()
                .sorted((b1, b2) -> b1.getPublisher().compareTo(b2.getPublisher()))
                .toList();
        sortedBooks3.stream().forEach(System.out::println);
    }
}
