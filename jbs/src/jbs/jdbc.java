
package jbs;

import java.sql.*;

public class jdbc {

    public static void main(String[] args) {

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            // Connect to MySQL
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc_demo?useSSL=false",
                "root",
                "KARTHI@1234V"
            );

            System.out.println("Database connected successfully");

            // Execute SQL Query
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM student");

            // Display records
            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " + rs.getString(2)
                );
            }

            // Close connection
            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
