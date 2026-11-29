import java.sql.*;

public class DBConnection {

    String url = "jdbc:mysql://localhost:3306/EmployeeDB";
    String username = "root";
    String password = "Admin@123";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}