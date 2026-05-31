import java.sql.*;

public class InsertApp {

    /**
     * Connect to the test.db database
     *
     * @return the Connection object
     */
    private Connection connect() {
        // SQLite connection string
        String url = "jdbc:sqlite:C:/db/web-login.db";
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }

    /**
     * Insert a new row into the warehouses table
     *
     * @param name
     */
    public void insert(int id, String name, String password) {
        String sql = "INSERT INTO users(id, name, password) VALUES(?, ?, ?)";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Установка значений по порядку их следования в SQL-запросе
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, password);

            pstmt.executeUpdate();
            System.out.println("User успешно добавлен.");

        } catch (SQLException e) {
            System.err.println("Ошибка при вставке: " + e.getMessage());
        }
    }

    /**
     * Read and print all users from the users table
     */
    public void selectAll() {
        String sql = "SELECT id, name, password FROM users";

        try (Connection conn = this.connect();
             Statement stmt  = conn.createStatement();
             ResultSet rs    = stmt.executeQuery(sql)) {

            System.out.println("\n=== Список всех пользователей ===");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        "\t Name: " + rs.getString("name") +
                        "\t Password: " + rs.getString("password"));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при чтении данных: " + e.getMessage());
        }
    }

    /**
     * Update data of a user specified by the id
     */
    public void update(int id, String name, String password) {
        String sql = "UPDATE users SET name = ?, password = ? WHERE id = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, password);
            pstmt.setInt(3, id);

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("User с ID " + id + " успешно обновлен.");
            } else {
                System.out.println("User с ID " + id + " не найден для обновления.");
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при обновлении: " + e.getMessage());
        }
    }

    /**
     * Delete a user specified by the id
     */
    public void delete(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("User с ID " + id + " успешно удален.");
            } else {
                System.out.println("User с ID " + id + " не найден для удаления.");
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при удалении: " + e.getMessage());
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        InsertApp app = new InsertApp();
        app.selectAll();

        //app.insert(3, "Third", "333");
        //app.selectAll();

        app.update(3, "New", "new");
        app.selectAll();

        app.delete(3);
        app.selectAll();
    }
}
