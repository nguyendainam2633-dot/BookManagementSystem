package bookstore;

import java.io.*;
import java.util.ArrayList;

public class BookList implements IDataManager {
    private ArrayList<Book> books;
    private String fileName;

    public BookList() {
        books = new ArrayList<>();
        fileName = "books.txt";
    }

    @Override
    public void loadFromFile() {
        books.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",", 6);
                if (parts.length == 6)
                    books.add(new Book(
                            parts[0], parts[1], parts[2], parts[3],
                            Double.parseDouble(parts[4].trim()),
                            Integer.parseInt(parts[5].trim())
                    ));
            }
        } catch (IOException e) {
            System.out.println("  [Warning] Cannot load " + fileName + ": " + e.getMessage());
        }
    }

    @Override
    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Book b : books) pw.println(b);
            System.out.println("  Books saved to " + fileName);
        } catch (IOException e) {
            System.out.println("  [Error] Cannot save " + fileName);
        }
    }

    public boolean addBook(Book book) {
        if (isDuplicatedId(book.getBookId())) return false;
        books.add(book);
        return true;
    }

    public Book searchBookById(String id) {
        for (Book b : books)
            if (b.getBookId().equalsIgnoreCase(id)) return b;
        return null;
    }

    public boolean updateBook(Book updated) {
        Book b = searchBookById(updated.getBookId());
        if (b == null) return false;
        b.setCategoryId(updated.getCategoryId());
        b.setTitle(updated.getTitle());
        b.setAuthor(updated.getAuthor());
        b.setPrice(updated.getPrice());
        b.setQuantity(updated.getQuantity());
        return true;
    }

    public boolean removeBook(String id) {
        Book b = searchBookById(id);
        if (b == null) return false;
        books.remove(b);
        return true;
    }

    public void listBooks(CategoryList categoryList) {
        if (books.isEmpty()) {
            System.out.println("  No books found.");
            return;
        }
        System.out.printf("  %-6s %-25s %-18s %8s %5s %-20s%n",
                "ID", "Title", "Author", "Price", "Qty", "Category");
        System.out.println("  " + "-".repeat(90));
        for (Book b : books) {
            Category c = categoryList.searchCategoryById(b.getCategoryId());
            String catName = (c != null) ? c.getCategoryName() : b.getCategoryId();
            System.out.printf("  %-6s %-25s %-18s %8.2f %5d %-20s%n",
                    b.getBookId(), b.getTitle(), b.getAuthor(),
                    b.getPrice(), b.getQuantity(), catName);
        }
    }

    public ArrayList<Book> searchBooksByTitle(String keyword) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books)
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                result.add(b);
        return result;
    }

    public ArrayList<Book> listBooksByCategory(String categoryId) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books)
            if (b.getCategoryId().equalsIgnoreCase(categoryId))
                result.add(b);
        return result;
    }

    public ArrayList<Book> listBooksByPrice(double maxPrice) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books)
            if (b.getPrice() <= maxPrice)
                result.add(b);
        return result;
    }

    public boolean hasBookInCategory(String categoryId) {
        for (Book b : books)
            if (b.getCategoryId().equalsIgnoreCase(categoryId))
                return true;
        return false;
    }

    public boolean isDuplicatedId(String id) {
        return searchBookById(id) != null;
    }

    public ArrayList<Book> getBooks() { return books; }
}