import java.util.List;
import java.util.Scanner;

class ShopSystem {
    private final Scanner scanner = new Scanner(System.in);
    private final Console io = new Console(scanner);

    private final ProductManager pm;
    private final UserManager um;

    public ShopSystem(String productFile, String userFile) {
        this.pm = new ProductManager(productFile);
        this.um = new UserManager(userFile);
    }

    public void run() {
        while (true) {
            System.out.println("\n===== HỆ THỐNG SHOP =====");
            System.out.println("1) Đăng nhập");
            System.out.println("0) Thoát");
            int choice = io.promptInt("Chọn: ", 0, 1);

            if (choice == 0) {
                System.out.println(">> Tạm biệt!");
                return;
            }
            String username = io.prompt("Username: ");
            String password = io.prompt("Password: ");

            User current = um.login(username, password);
            if (current == null) {
                System.out.println(">> Sai tài khoản/mật khẩu!");
                continue;
            }

            System.out.printf(">> Xin chào %s (%s)%n", current.getFullName(), current.getRole());
            if (current.getRole().equals("admin")) {
                adminMenu(current);
            } else {
                customerMenu(current);
            }
        }
    }

    /* -------- Admin menus -------- */
    private void adminMenu(User current) {
        while (true) {
            System.out.println("\n===== MENU ADMIN =====");
            System.out.println("1) Quản lý sản phẩm");
            System.out.println("2) Quản lý user");
            System.out.println("3) Đổi mật khẩu của tôi");
            System.out.println("9) Đăng xuất");
            int choice = io.promptInt("Chọn: ", 1, 9);

            switch (choice) {
                case 1 -> productCrudMenu();
                case 2 -> userCrudMenu(current);
                case 3 -> changeOwnPassword(current);
                case 9 -> { System.out.println(">> Đăng xuất..."); return; }
            }
        }
    }

    private void productCrudMenu() {
        while (true) {
            System.out.println("\n--- CRUD SẢN PHẨM ---");
            System.out.println("1) Thêm");
            System.out.println("2) Danh sách");
            System.out.println("3) Tìm theo mã");
            System.out.println("4) Sửa");
            System.out.println("5) Xóa");
            System.out.println("0) Quay lại");
            int c = io.promptInt("Chọn: ", 0, 5);

            switch (c) {
                case 1 -> {
                    String id = io.prompt("Mã: ");
                    if (pm.exists(id)) { System.out.println(">> Trùng mã!"); break; }
                    String name = io.prompt("Tên: ");
                    double price = io.promptDouble("Giá: ", 0.0, null);
                    int qty = io.promptInt("Số lượng: ", 0, null);
                    try {
                        pm.create(new Product(id, name, price, qty));
                        System.out.println(">> Thêm OK");
                    } catch (IllegalArgumentException e) {
                        System.out.println(">> Lỗi: " + e.getMessage());
                    }
                }
                case 2 -> {
                    List<Product> all = pm.getAll();
                    if (all.isEmpty()) System.out.println(">> (trống)");
                    else all.forEach(System.out::println);
                }
                case 3 -> {
                    String id = io.prompt("Nhập mã: ");
                    Product p = pm.read(id);
                    System.out.println(p == null ? ">> Không tìm thấy" : p.toString());
                }
                case 4 -> {
                    String id = io.prompt("Mã cần sửa: ");
                    Product p = pm.read(id);
                    if (p == null) { System.out.println(">> Không tìm thấy"); break; }
                    String newName = io.prompt("Tên mới (bỏ trống = giữ nguyên): ");
                    String sPrice = io.prompt("Giá mới (bỏ trống = giữ nguyên): ");
                    String sQty = io.prompt("SL mới (bỏ trống = giữ nguyên): ");
                    try {
                        Double np = sPrice.isBlank() ? null : Double.parseDouble(sPrice);
                        Integer nq = sQty.isBlank() ? null : Integer.parseInt(sQty);
                        boolean ok = pm.update(id, newName.isBlank() ? null : newName, np, nq);
                        System.out.println(ok ? ">> Sửa OK" : ">> Sửa thất bại");
                    } catch (NumberFormatException e) {
                        System.out.println(">> Giá/SL phải là số!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(">> Lỗi: " + e.getMessage());
                    }
                }
                case 5 -> {
                    String id = io.prompt("Mã cần xóa: ");
                    boolean ok = pm.delete(id);
                    System.out.println(ok ? ">> Xóa OK" : ">> Không tìm thấy");
                }
                case 0 -> { return; }
            }
        }
    }

    private void userCrudMenu(User currentAdmin) {
        while (true) {
            System.out.println("\n--- CRUD USER ---");
            System.out.println("1) Thêm user");
            System.out.println("2) Danh sách user");
            System.out.println("3) Tìm theo username");
            System.out.println("4) Sửa thông tin (fullName/role)");
            System.out.println("5) Đổi mật khẩu user");
            System.out.println("6) Xóa user");
            System.out.println("0) Quay lại");
            int c = io.promptInt("Chọn: ", 0, 6);

            switch (c) {
                case 1 -> {
                    String u = io.prompt("Username: ");
                    if (um.exists(u)) { System.out.println(">> Trùng username!"); break; }
                    String p = io.prompt("Password: ");
                    String fn = io.prompt("Họ tên: ");
                    String r = io.prompt("Role (admin/customer): ").toLowerCase();
                    try {
                        boolean ok = um.create(new User(u, p, fn, r));
                        System.out.println(ok ? ">> Thêm OK" : ">> Thêm thất bại");
                    } catch (IllegalArgumentException e) {
                        System.out.println(">> Lỗi: " + e.getMessage());
                    }
                }
                case 2 -> {
                    List<User> all = um.getAll();
                    if (all.isEmpty()) System.out.println(">> (trống)");
                    else all.forEach(System.out::println);
                }
                case 3 -> {
                    String u = io.prompt("Nhập username: ");
                    User us = um.read(u);
                    System.out.println(us == null ? ">> Không tìm thấy" : us.toString());
                }
                case 4 -> {
                    String u = io.prompt("Username cần sửa: ");
                    User us = um.read(u);
                    if (us == null) { System.out.println(">> Không tìm thấy"); break; }
                    String fn = io.prompt("Full name mới (bỏ trống = giữ nguyên): ");
                    String r = io.prompt("Role mới (admin/customer, bỏ trống = giữ nguyên): ");
                    try {
                        boolean ok = um.updateProfile(u, fn.isBlank() ? null : fn, r.isBlank() ? null : r);
                        System.out.println(ok ? ">> Sửa OK" : ">> Sửa thất bại");
                    } catch (IllegalArgumentException e) {
                        System.out.println(">> Lỗi: " + e.getMessage());
                    }
                }
                case 5 -> {
                    String u = io.prompt("Username cần đổi mật khẩu: ");
                    if (currentAdmin.getUsername().equalsIgnoreCase(u)) {
                        System.out.println(">> Admin có thể đổi mật khẩu của chính mình ở mục 'Đổi mật khẩu của tôi'.");
                    }
                    String np = io.prompt("Mật khẩu mới: ");
                    boolean ok = um.changePassword(u, np);
                    System.out.println(ok ? ">> Đổi OK" : ">> Không tìm thấy user");
                }
                case 6 -> {
                    String u = io.prompt("Username cần xóa: ");
                    if (currentAdmin.getUsername().equalsIgnoreCase(u)) {
                        System.out.println(">> Không thể xóa chính mình!");
                        break;
                    }
                    boolean ok = um.delete(u);
                    System.out.println(ok ? ">> Xóa OK" : ">> Không tìm thấy user");
                }
                case 0 -> { return; }
            }
        }
    }

    private void changeOwnPassword(User current) {
        String old = io.prompt("Mật khẩu cũ: ");
        if (!current.getPassword().equals(old)) {
            System.out.println(">> Sai mật khẩu cũ!");
            return;
        }
        String np = io.prompt("Mật khẩu mới: ");
        boolean ok = um.changePassword(current.getUsername(), np);
        System.out.println(ok ? ">> Đổi mật khẩu OK" : ">> Lỗi đổi mật khẩu");
    }

    /* -------- Customer menus -------- */
    private void customerMenu(User current) {
        while (true) {
            System.out.println("\n===== MENU KHÁCH HÀNG =====");
            System.out.println("1) Xem sản phẩm");
            System.out.println("2) Mua hàng");
            System.out.println("3) Đổi mật khẩu");
            System.out.println("9) Đăng xuất");
            int c = io.promptInt("Chọn: ", 1, 9);

            switch (c) {
                case 1 -> {
                    List<Product> all = pm.getAll();
                    if (all.isEmpty()) System.out.println(">> (trống)");
                    else all.forEach(System.out::println);
                }
                case 2 -> {
                    List<Product> all = pm.getAll();
                    if (all.isEmpty()) { System.out.println(">> Chưa có sản phẩm!"); break; }
                    all.forEach(System.out::println);
                    String id = io.prompt("Nhập mã sản phẩm: ");
                    int qty = io.promptInt("Số lượng mua: ", 1, null);
                    pm.buy(id, qty); // auto-save trong hàm buy
                }
                case 3 -> {
                    String old = io.prompt("Mật khẩu cũ: ");
                    if (!current.getPassword().equals(old)) {
                        System.out.println(">> Sai mật khẩu cũ!");
                        break;
                    }
                    String np = io.prompt("Mật khẩu mới: ");
                    boolean ok = um.changePassword(current.getUsername(), np);
                    System.out.println(ok ? ">> Đổi mật khẩu OK" : ">> Lỗi đổi mật khẩu");
                }
                case 9 -> { System.out.println(">> Đăng xuất..."); return; }
            }
        }
    }
}


