package bookstore;

import java.util.ArrayList;

public class Menu {
    private ArrayList<String> options;

    public Menu() {
        options = new ArrayList<>();
    }

    public void addOption(String option) {
        options.add(option);
    }

    public void showMenu() {
        System.out.println("\n========== BOOKSTORE MANAGEMENT ==========");
        for (int i = 0; i < options.size(); i++) {
            System.out.printf("  %2d. %s%n", i + 1, options.get(i));
        }
        System.out.println("==========================================");
    }

    public int getChoice() {
        System.out.print("Your choice: ");
        try {
            return Integer.parseInt(new java.util.Scanner(System.in).nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}