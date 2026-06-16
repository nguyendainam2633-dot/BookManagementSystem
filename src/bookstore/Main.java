package bookstore;

import java.util.ArrayList;

public class Main {
    private Menu menu;
    private Inputter inputter;
    private CategoryList categoryList;
    private BookList bookList;
    private boolean changed;

    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {
        // Khởi tạo
        inputter = new Inputter();
        categoryList = new CategoryList();
        bookList = new BookList();
        changed = false;

        // Load dữ liệu từ file
        categoryList.loadFromFile();
        bookList.loadFromFile();

        // Tạo menu
        menu = new Menu();
        menu.addOption("List all categories");
        menu.addOption("Add new category");
        menu.addOption("Search category by ID");
        menu.addOption("Update category by ID");
        menu.addOption("List all books");
        menu.addOption("Add new book");
        menu.addOption("Search book by ID");
        menu.addOption("Update book by ID");
        menu.addOption("Remove book by ID");
        menu.addOption("Search books by title");
        menu.addOption("List books by category");
        menu.addOption("List books by max price");
        menu.addOption("Save data to files");
        menu.addOption("Quit");

        int choice;
        do {
            menu.showMenu();
            choice = inputter.inputInt("Your choice", 1);
            System.out.println();
            switch (choice) {
                case 1  -> listCategories();
                case 2  -> addCategory();
                case 3  -> searchCategoryById();
                case 4  -> updateCategory();
                case 5  -> listBooks();
                case 6  -> addBook();
                case 7  -> searchBookById();
                case 8  -> updateBook();
                case 9  -> removeBook();
                case 10 -> searchBooksByTitle();
                case 11 -> listBooksByCategory();
                case 12 -> listBooksByMaxPrice();
                case 13 -> saveAll();
                case 14 -> quit();
                default -> System.out.println("  Invalid choice! Please enter 1-14.");
            }
        } while (choice != 14);
    }

    // ==================== CATEGORY OPERATIONS ====================

    private void listCategories() {
        System.out.println("--- LIST ALL CATEGORIES ---");
        categoryList.listCategories();
    }

    private void addCategory() {
        System.out.println("--- ADD NEW CATEGORY ---");
        String id;
        while (true) {
            id = inputter.inputCategoryId();
            if (!categoryList.isDuplicatedId(id)) break;
            System.out.println("  Category ID already exists! Please try another.");
        }
        String name = inputter.inputNonBlank("  Category Name: ");
        String desc = inputter.inputNonBlank("  Description: ");

        boolean ok = categoryList.addCategory(new Category(id, name, desc));
        System.out.println(ok ? "  Category added successfully!" : "  Failed to add category.");
        changed = true;
    }

    private void searchCategoryById() {
        System.out.println("--- SEARCH CATEGORY BY ID ---");
        String id = inputter.inputNonBlank("  Enter Category ID: ");
        Category c = categoryList.searchCategoryById(id);
        if (c == null) {
            System.out.println("  This category does not exist!");
        } else {
            System.out.printf("  %-6s %-25s %-20s%n", "ID", "Name", "Description");
            System.out.println("  " + "-".repeat(55));
            System.out.printf("  %-6s %-25s %-20s%n",
                    c.getCategoryId(), c.getCategoryName(), c.getDescription());
        }
    }

    private void updateCategory() {
        System.out.println("--- UPDATE CATEGORY ---");
        String id = inputter.inputNonBlank("  Enter Category ID to update: ");
        Category c = categoryList.searchCategoryById(id);
        if (c == null) { System.out.println("  This category does not exist!"); return; }

        System.out.println("  Current: " + c.getCategoryName() + " | " + c.getDescription());
        String name = inputter.inputString("  New name (Enter to skip): ");
        String desc = inputter.inputString("  New description (Enter to skip): ");

        categoryList.updateCategory(id, name, desc);
        System.out.println("  Category updated successfully!");
        changed = true;
    }

    // ==================== BOOK OPERATIONS ====================

    private void listBooks() {
        System.out.println("--- LIST ALL BOOKS ---");
        bookList.listBooks(categoryList);
    }

    private void addBook() {
        System.out.println("--- ADD NEW BOOK ---");
        System.out.println("  Available categories:");
        categoryList.listCategories();

        String bookId;
        while (true) {
            bookId = inputter.inputBookId();
            if (!bookList.isDuplicatedId(bookId)) break;
            System.out.println("  Book ID already exists! Please try another.");
        }

        String catId;
        while (true) {
            catId = inputter.inputCategoryId();
            if (categoryList.isDuplicatedId(catId)) break;
            System.out.println("  Category does not exist! Please choose from the list above.");
        }

        String title  = inputter.inputNonBlank("  Title: ");
        String author = inputter.inputNonBlank("  Author: ");
        double price  = inputter.inputDouble("  Price: ", 0);
        int qty       = inputter.inputInt("  Quantity: ", 0);

        boolean ok = bookList.addBook(new Book(bookId, catId, title, author, price, qty));
        System.out.println(ok ? "  Book added successfully!" : "  Failed to add book.");
        changed = true;
    }

    private void searchBookById() {
        System.out.println("--- SEARCH BOOK BY ID ---");
        String id = inputter.inputNonBlank("  Enter Book ID: ");
        Book b = bookList.searchBookById(id);
        if (b == null) {
            System.out.println("  This book does not exist!");
        } else {
            Category c = categoryList.searchCategoryById(b.getCategoryId());
            String catName = (c != null) ? c.getCategoryName() : b.getCategoryId();
            System.out.println("  ID     : " + b.getBookId());
            System.out.println("  Title  : " + b.getTitle());
            System.out.println("  Author : " + b.getAuthor());
            System.out.printf ("  Price  : %.2f%n", b.getPrice());
            System.out.println("  Qty    : " + b.getQuantity());
            System.out.println("  Category: " + catName);
        }
    }

    private void updateBook() {
        System.out.println("--- UPDATE BOOK ---");
        String id = inputter.inputNonBlank("  Enter Book ID to update: ");
        Book b = bookList.searchBookById(id);
        if (b == null) { System.out.println("  This book does not exist!"); return; }

        System.out.println("  Current book: " + b.getTitle() + " by " + b.getAuthor());

        // Category ID
        String catId = inputter.inputString("  New Category ID (Enter to skip): ");
        if (!catId.isEmpty()) {
            if (categoryList.isDuplicatedId(catId)) b.setCategoryId(catId);
            else System.out.println("  Category not found, keeping old value.");
        }

        String title = inputter.inputString("  New title (Enter to skip): ");
        if (!title.isEmpty()) b.setTitle(title);

        String author = inputter.inputString("  New author (Enter to skip): ");
        if (!author.isEmpty()) b.setAuthor(author);

        String priceStr = inputter.inputString("  New price (Enter to skip): ");
        if (!priceStr.isEmpty()) {
            try {
                double p = Double.parseDouble(priceStr);
                if (p > 0) b.setPrice(p);
                else System.out.println("  Invalid price, keeping old value.");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid price, keeping old value.");
            }
        }

        String qtyStr = inputter.inputString("  New quantity (Enter to skip): ");
        if (!qtyStr.isEmpty()) {
            try {
                int q = Integer.parseInt(qtyStr);
                if (q >= 0) b.setQuantity(q);
                else System.out.println("  Invalid quantity, keeping old value.");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid quantity, keeping old value.");
            }
        }

        bookList.updateBook(b);
        System.out.println("  Book updated successfully!");
        changed = true;
    }

    private void removeBook() {
        System.out.println("--- REMOVE BOOK ---");
        String id = inputter.inputNonBlank("  Enter Book ID to remove: ");
        Book b = bookList.searchBookById(id);
        if (b == null) { System.out.println("  This book does not exist!"); return; }

        System.out.println("  Book found: " + b.getTitle());
        if (inputter.confirm("  Are you sure you want to remove this book?")) {
            bookList.removeBook(id);
            System.out.println("  Book removed successfully!");
            changed = true;
        } else {
            System.out.println("  Remove cancelled.");
        }
    }

    private void searchBooksByTitle() {
        System.out.println("--- SEARCH BOOKS BY TITLE ---");
        String keyword = inputter.inputNonBlank("  Enter keyword: ");
        ArrayList<Book> result = bookList.searchBooksByTitle(keyword);
        if (result.isEmpty()) {
            System.out.println("  No books found with keyword: \"" + keyword + "\"");
        } else {
            System.out.printf("  %-6s %-25s %-18s %8s%n", "ID", "Title", "Author", "Price");
            System.out.println("  " + "-".repeat(62));
            for (Book b : result)
                System.out.printf("  %-6s %-25s %-18s %8.2f%n",
                        b.getBookId(), b.getTitle(), b.getAuthor(), b.getPrice());
        }
    }

    private void listBooksByCategory() {
        System.out.println("--- LIST BOOKS BY CATEGORY ---");
        categoryList.listCategories();
        String catId = inputter.inputCategoryId();
        if (categoryList.searchCategoryById(catId) == null) {
            System.out.println("  This category does not exist!");
            return;
        }
        ArrayList<Book> result = bookList.listBooksByCategory(catId);
        if (result.isEmpty()) {
            System.out.println("  No books found in this category.");
        } else {
            System.out.printf("  %-6s %-25s %-18s %8s%n", "ID", "Title", "Author", "Price");
            System.out.println("  " + "-".repeat(62));
            for (Book b : result)
                System.out.printf("  %-6s %-25s %-18s %8.2f%n",
                        b.getBookId(), b.getTitle(), b.getAuthor(), b.getPrice());
        }
    }

    private void listBooksByMaxPrice() {
        System.out.println("--- LIST BOOKS BY MAX PRICE ---");
        double max = inputter.inputDouble("  Enter max price: ", 0);
        ArrayList<Book> result = bookList.listBooksByPrice(max);
        if (result.isEmpty()) {
            System.out.println("  No books found with price <= " + max);
        } else {
            System.out.printf("  %-6s %-25s %-18s %8s%n", "ID", "Title", "Author", "Price");
            System.out.println("  " + "-".repeat(62));
            for (Book b : result)
                System.out.printf("  %-6s %-25s %-18s %8.2f%n",
                        b.getBookId(), b.getTitle(), b.getAuthor(), b.getPrice());
        }
    }

    // ==================== SAVE & QUIT ====================

    private void saveAll() {
        categoryList.saveToFile();
        bookList.saveToFile();
        changed = false;
    }

    private void quit() {
        if (changed) {
            System.out.println("--- QUIT ---");
            if (inputter.confirm("  You have unsaved changes. Save before exiting?")) {
                saveAll();
            }
        }
        System.out.println("  Goodbye! Thank you for using Bookstore Management.");
    }
}