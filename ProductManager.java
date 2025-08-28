import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class ProductManager {
    private final Map<String, Product> products = new LinkedHashMap<>();

    private final String file;

    public ProductManager(String productFile) {
        this.file = productFile;
        load();
    }

    public List<Product> getAll() { return new ArrayList<>(products.values()); }
    public boolean exists(String id) { return products.containsKey(id.toLowerCase()); }

    public boolean create(Product p) {
        String key = p.getId().toLowerCase();
        if (products.containsKey(key)) return false;
        products.put(key, p);
        save();
        return true;
    }

    public Product read(String id) {
        return products.get(id.toLowerCase());
    }

    public boolean update(String id, String newName, Double newPrice, Integer newQty) {
        Product p = products.get(id.toLowerCase());
        if (p == null) return false;
        if (newName != null) p.setName(newName);
        if (newPrice != null) p.setPrice(newPrice);
        if (newQty != null) p.setQuantity(newQty);
        save();
        return true;
    }

    public boolean delete(String id) {
        Product removed = products.remove(id.toLowerCase());
        if (removed != null) {
            save();
            return true;
        }
        return false;
    }

    public boolean buy(String id, int amount) {
        Product p = read(id);
        if (p == null) {
            System.out.println(">> Không tìm thấy sản phẩm!");
            return false;
        }
        if (amount <= 0) {
            System.out.println(">> Số lượng không hợp lệ!");
            return false;
        }
        if (p.getQuantity() < amount) {
            System.out.println(">> Không đủ hàng! Còn: " + p.getQuantity());
            return false;
        }
        p.setQuantity(p.getQuantity() - amount);
        System.out.printf(">> Mua thành công %d x %s. Tổng: %.2f VND%n",
                amount, p.getName(), p.getPrice() * amount);
        save(); // auto-save sau khi mua
        return true;
    }

    public void save() {
        FileStore.writeLines(file, getAll(), Product::toFileString);
    }

    public void load() {
        products.clear();
        List<Product> list = FileStore.readLines(file, Product::fromFileString);
        for (Product p : list) products.put(p.getId().toLowerCase(), p);
    }
}
