import java.util.Scanner;

class Console {
    private final Scanner sc;

    public Console(Scanner sc) { this.sc = sc; }

    public String prompt(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    public int promptInt(String msg, Integer min, Integer max) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (min != null && v < min) { System.out.println("  * Phải >= " + min); continue; }
                if (max != null && v > max) { System.out.println("  * Phải <= " + max); continue; }
                return v;
            } catch (NumberFormatException e) { System.out.println("  * Nhập số nguyên!"); }
        }
    }

    public double promptDouble(String msg, Double min, Double max) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            try {
                double v = Double.parseDouble(s);
                if (min != null && v < min) { System.out.println("  * Phải >= " + min); continue; }
                if (max != null && v > max) { System.out.println("  * Phải <= " + max); continue; }
                return v;
            } catch (NumberFormatException e) { System.out.println("  * Nhập số!"); }
        }
    }

    public void pause() {
        System.out.print("Nhấn Enter để tiếp tục...");
        sc.nextLine();
    }
}
