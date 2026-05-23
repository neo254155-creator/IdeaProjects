import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbc {
    public static void main(String[] args) throws Exception {

        Class.forName("org.postgresql.Driver");

        String url = "jdbc:postgresql://localhost:5432/startersql";
        String user = "postgres";
        String password = System.getenv("DB_PASSWORD");

        Connection conn = DriverManager.getConnection(url, user, password);

        System.out.println("Connected!");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM students");
        
        String first_name ,course;
        while(rs.next()){
System.out.println( "first_name: " + rs.getString("first_name") +", "+ " course: " + rs.getString("course"));
        }
    }
}