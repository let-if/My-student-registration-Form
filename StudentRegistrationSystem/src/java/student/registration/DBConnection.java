package student.registration;
import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        // Driver for MariaDB/MySQL in XAMPP
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // URL: localhost, Port: 3306, DB Name: student_db
        // User: root, Password: "" (empty for XAMPP)
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db", "root", "");
    }
}