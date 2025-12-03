package stream;

import java.util.Objects;

public class Book implements Comparable<Book> {
    private String title;
    private int price;
    private String publisher;
    private boolean isEbook;

    public Book(String title, int price) {
        super();
        this.title = title;
        this.price = price;
    }

    public Book(String title, int price, String publisher, boolean isEbook) {
        super();
        this.title = title;
        this.price = price;
        this.publisher = publisher;
        this.isEbook = isEbook;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public boolean isEbook() {
        return isEbook;
    }

    public void setEbook(boolean isEbook) {
        this.isEbook = isEbook;
    }

    @Override
    public int compareTo(Book book) {
        return this.title.compareTo(book.title);
    }

    @Override
    public String toString() {
        return "Book [title=" + title + ", price=" + price + ", publisher=" + publisher + ", isEbook=" + isEbook
                + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Book))
            return false;
        Book book = (Book) obj;
        return Objects.equals(title, book.title) && price == book.price;
    }
}