class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;

    public Product(String id, String name, double price, int quantity) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Id không hợp lệ");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Tên không hợp lệ");
        if (price < 0) throw new IllegalArgumentException("Giá phải >= 0");
        if (quantity < 0) throw new IllegalArgumentException("Số lượng phải >= 0");
        this.id = id.trim();
        this.name = name.trim();
        this.price = price;
        this.quantity = quantity;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Tên không hợp lệ");
        this.name = name.trim();
    }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Giá phải >= 0");
        this.price = price;
    }
    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Số lượng phải >= 0");
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("Mã: %s | Tên: %s | Giá: %.2f | SL: %d",
                id, name, price, quantity);
    }

    // Lưu file CSV đơn giản (không chứa dấu phẩy trong name)
    public String toFileString() {
        return id + "," + name + "," + price + "," + quantity;
    }

    public static Product fromFileString(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length != 4) return null;
        String id = parts[0];
        String name = parts[1];
        double price = Double.parseDouble(parts[2]);
        int qty = Integer.parseInt(parts[3]);
        return new Product(id, name, price, qty);
    }
}
