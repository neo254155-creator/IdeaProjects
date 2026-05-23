
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class PreparedSt {
    public static void main (String args[])throws Exception {

    Class.forName("org.postgresql.Driver");

    String var1 = "jdbc:postgresql://localhost:5432/startersql";
      String var2 = "postgres";
      String var3 = System.getenv("DB_PASSWORD");
      Connection con = DriverManager.getConnection(var1, var2, var3);

PreparedStatement   st = con.prepareStatement("SELECT * FROM students where student_id<=? ");
Scanner sc = new Scanner(System.in);
System.out.println("Enter the student id: ");
int id = sc.nextInt();
st.setInt(1, id);
ResultSet rs = st.executeQuery();
while(rs.next()){
System.out.println("first_name: " + rs.getString("first_name") +", "+ " course: " + rs.getString("course"));
System.out.println("email:"+ rs.getString("email")+","+ " date_of_birth: " + rs.getString("date_of_birth"));
    }
}
}
