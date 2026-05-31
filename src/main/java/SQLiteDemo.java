import java.sql.*;

public class SQLiteDemo {

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:sqlite:C:/db/web-login.db";
        String query = "SELECT * FROM Users";

        Connection connection = DriverManager.getConnection(url);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        while (resultSet.next()) {
            // System.out.println("id: " + resultSet.getString("id") + ", Name: " + resultSet.getString("Name") + ", Password: " + resultSet.getString("Password"));
            System.out.printf("| %s | %-20s | %-20s |\n", resultSet.getString("id"), resultSet.getString("name"), resultSet.getString("password"));
        }
    }
}
