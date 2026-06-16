package bookstore;

import java.util.Scanner;

public class Inputter {
    private Scanner sc;

    public Inputter() {
        sc = new Scanner(System.in);
    }

    // Nhập chuỗi bất kỳ (có thể rỗng)
    public String inputString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    // Nhập chuỗi không được rỗng
    public String inputNonBlank(String msg) {
        while (true) {
            String s = inputString(msg);
            if (!s.isEmpty()) return s;
            System.out.println("  Input cannot be empty. Please try again.");
        }
    }

    // Nhập số nguyên >= min
    public int inputInt(String msg, int min) {
        while (true) {
            try {
                int v = Integer.parseInt(inputNonBlank(msg));
                if (v >= min) return v;
                System.out.println("  Value must be >= " + min);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid integer. Please try again.");
            }
        }
    }

    // Nhập số thực > min
    public double inputDouble(String msg, double min) {
        while (true) {
            try {
                double v = Double.parseDouble(inputNonBlank(msg));
                if (v > min) return v;
                System.out.println("  Value must be > " + min);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid number. Please try again.");
            }
        }
    }

    // Nhập Category ID đúng format C00
    public String inputCategoryId() {
        while (true) {
            String id = inputNonBlank("  Category ID (format C + 2 digits, e.g. C01): ");
            if (id.matches("C\\d{2}")) return id.toUpperCase();
            System.out.println("  Invalid format! Must be C followed by 2 digits (e.g. C01).");
        }
    }

    // Nhập Book ID đúng format B000
    public String inputBookId() {
        while (true) {
            String id = inputNonBlank("  Book ID (format B + 3 digits, e.g. B001): ");
            if (id.matches("B\\d{3}")) return id.toUpperCase();
            System.out.println("  Invalid format! Must be B followed by 3 digits (e.g. B001).");
        }
    }

    // Xác nhận Y/N
    public boolean confirm(String msg) {
        while (true) {
            String s = inputString(msg + " (Y/N): ").toUpperCase();
            if (s.equals("Y")) return true;
            if (s.equals("N")) return false;
            System.out.println("  Please enter Y or N.");
        }
    }
}