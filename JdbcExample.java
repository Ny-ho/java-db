import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcExample{
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASS = "password";

    public static void main (String[] args){
        Connection conn = null;
        Statement stmt = null;
        
        try {
            // Register JDBC driver
            Class.forName(JDBC_DRIVER);
            
            // Open connection
            System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            
            // Create table
            stmt = conn.createStatement();
            String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "name VARCHAR(50), " +
                "age INT, " +
                "gpa DECIMAL(3,2))";
            stmt.execute(createTableSQL);
            System.out.println("Table created successfully!");
            
            // Insert data
            String insertSQL = "INSERT INTO students (name, age, gpa) VALUES ('John', 20, 3.8)";
            stmt.executeUpdate(insertSQL);
            System.out.println("Data inserted!");
            
            // Query data
            String selectSQL = "SELECT * FROM students";
            ResultSet rs = stmt.executeQuery(selectSQL);
            
            while(rs.next()){
                System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + 
                    ", Age: " + rs.getInt("age") + ", GPA: " + rs.getDouble("gpa"));
            }
            rs.close();
            
        } catch(Exception e){
            e.printStackTrace();
        } finally {
            try{
                if(stmt != null) stmt.close();
                if(conn != null) conn.close();
            } catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
