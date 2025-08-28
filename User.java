class User {
    private String username; // duy nhất
    private String password;
    private String fullName;
    private String role; // admin | customer

    public User(String username, String password, String fullName, String role) {
        if (username == null || username.isBlank()) throw new IllegalArgumentException("Username không hợp lệ");
        if (password == null || password.isBlank()) throw new IllegalArgumentException("Password không hợp lệ");
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("Full name không hợp lệ");
        role = role == null ? "" : role.trim().toLowerCase();
        if (!role.equals("admin") && !role.equals("customer"))
            throw new IllegalArgumentException("Role phải là admin hoặc customer");
        this.username = username.trim();
        this.password = password;
        this.fullName = fullName.trim();
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }

    public void setPassword(String password) {
        if (password == null || password.isBlank()) throw new IllegalArgumentException("Password không hợp lệ");
        this.password = password;
    }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("Full name không hợp lệ");
        this.fullName = fullName.trim();
    }
    public void setRole(String role) {
        role = role == null ? "" : role.trim().toLowerCase();
        if (!role.equals("admin") && !role.equals("customer"))
            throw new IllegalArgumentException("Role phải là admin hoặc customer");
        this.role = role;
    }

    public String toFileString() {
        return username + "," + password + "," + fullName + "," + role;
    }

    public static User fromFileString(String line) {
        String[] p = line.split(",", -1);
        if (p.length != 4) return null;
        return new User(p[0], p[1], p[2], p[3]);
    }

    @Override
    public String toString() {
        return String.format("Username: %s | Họ tên: %s | Vai trò: %s", username, fullName, role);
    }
}

