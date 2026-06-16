package bookstore;

import java.io.*;
import java.util.ArrayList;

public class CategoryList implements IDataManager {
    private ArrayList<Category> categories;
    private String fileName;

    public CategoryList() {
        categories = new ArrayList<>();
        fileName = "categories.txt";
    }

    @Override
    public void loadFromFile() {
        categories.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",", 3);
                if (parts.length == 3)
                    categories.add(new Category(parts[0], parts[1], parts[2]));
            }
        } catch (IOException e) {
            System.out.println("  [Warning] Cannot load " + fileName + ": " + e.getMessage());
        }
    }

    @Override
    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Category c : categories) pw.println(c);
            System.out.println("  Categories saved to " + fileName);
        } catch (IOException e) {
            System.out.println("  [Error] Cannot save " + fileName);
        }
    }

    public boolean addCategory(Category category) {
        if (isDuplicatedId(category.getCategoryId())) return false;
        categories.add(category);
        return true;
    }

    public Category searchCategoryById(String id) {
        for (Category c : categories)
            if (c.getCategoryId().equalsIgnoreCase(id)) return c;
        return null;
    }

    public boolean updateCategory(String id, String categoryName, String description) {
        Category c = searchCategoryById(id);
        if (c == null) return false;
        if (!categoryName.isEmpty()) c.setCategoryName(categoryName);
        if (!description.isEmpty()) c.setDescription(description);
        return true;
    }

    public boolean removeCategory(String id) {
        Category c = searchCategoryById(id);
        if (c == null) return false;
        categories.remove(c);
        return true;
    }

    public void listCategories() {
        if (categories.isEmpty()) {
            System.out.println("  No categories found.");
            return;
        }
        System.out.printf("  %-6s %-25s %-20s%n", "ID", "Name", "Description");
        System.out.println("  " + "-".repeat(55));
        for (Category c : categories)
            System.out.printf("  %-6s %-25s %-20s%n",
                    c.getCategoryId(), c.getCategoryName(), c.getDescription());
    }

    public boolean isDuplicatedId(String id) {
        return searchCategoryById(id) != null;
    }

    public ArrayList<Category> getCategories() { return categories; }
}