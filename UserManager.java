import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class UserManager {
    private final Map<String, User> users = new LinkedHashMap<>();
    private final String file;

    public UserManager(String userFile) {
        this.file = userFile;
        load();
        // nếu chưa có admin nào → tạo admin mặc định
        if (users.values().stream().noneMatch(u -> u.getRole().equals("admin"))) {
            User admin = new User("admin", "admin", "Administrator", "admin");
            users.put(admin.getUsername().toLowerCase(), admin);
            save();
            System.out.println(">> Khởi tạo admin mặc định: admin/admin");
        }
    }

    public List<User> getAll() { return new ArrayList<>(users.values()); }
    public boolean exists(String username) { return users.containsKey(username.toLowerCase()); }

    public boolean create(User u) {
        String key = u.getUsername().toLowerCase();
        if (users.containsKey(key)) return false;
        users.put(key, u);
        save();
        return true;
    }

    public User read(String username) {
        return users.get(username.toLowerCase());
    }

    public boolean updateProfile(String username, String fullName, String role) {
        User u = read(username);
        if (u == null) return false;
        if (fullName != null) u.setFullName(fullName);
        if (role != null) u.setRole(role);
        save();
        return true;
    }

    public boolean changePassword(String username, String newPass) {
        User u = read(username);
        if (u == null) return false;
        u.setPassword(newPass);
        save();
        return true;
    }

    public boolean delete(String username) {
        User removed = users.remove(username.toLowerCase());
        if (removed != null) {
            save();
            return true;
        }
        return false;
    }

    public User login(String username, String password) {
        User u = read(username);
        if (u == null) return null;
        return u.getPassword().equals(password) ? u : null;
    }

    public void save() {
        FileStore.writeLines(file, getAll(), User::toFileString);
    }

    public void load() {
        users.clear();
        List<User> list = FileStore.readLines(file, User::fromFileString);
        for (User u : list) users.put(u.getUsername().toLowerCase(), u);
    }
}
