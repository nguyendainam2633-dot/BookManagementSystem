package bookstore;

public class Book {
    private String bookId;
    private String categoryId;
    private String title;
    private String author;
    private double price;
    private int quantity;

    public Book() {}

    public Book(String bookId, String categoryId, String title,
                String author, double price, int quantity) {
        this.bookId = bookId.trim();
        this.categoryId = categoryId.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.price = price;
        this.quantity = quantity;
    }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return bookId + ", " + categoryId + ", " + title + ", "
                + author + ", " + price + ", " + quantity;
    }
}