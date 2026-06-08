import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java - Creates JDBC connection to MySQL database.
 */
public class DBConnection {

    // Change username and password as per your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Anujnegi@7637";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load MySQL JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Return database connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
