package jdbc_test;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisplayStudents {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "KARTHI@1234V";

        String query = "SELECT * FROM student";

        try {
   
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Connected to MySQL successfully!");

          
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

        
            System.out.println("\nStudent Records");
            System.out.println("----------------------------------");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String department = rs.getString("department");
        

                System.out.println("ID         : " + id);
                System.out.println("Name       : " + name);
                System.out.println("Department : " + department);
               
                System.out.println("----------------------------------");
            }

         
            rs.close();
            ps.close();
            con.close();

            System.out.println("Connection closed successfully.");

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
        
    }
}