

import java.sql.*;
import java.util.Scanner;

public class sc {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Name: A Karthikeyan");
        System.out.println("Register No: 2117250020186");

        System.out.print("Enter Database URL: ");
        String url = sc.nextLine();

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        System.out.print("Enter Table Name: ");
        String table = sc.nextLine();

        if (!table.matches("[A-Za-z0-9_]+")) {
            System.out.println("Invalid table name.");
            return;
        }

        try {
            Connection con =
                DriverManager.getConnection(url, user, pass);

            System.out.println("Database connected successfully!");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM " + table);

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt(1) + " " + rs.getString(2));
            }

            if (!found) {
                System.out.println("No records found.");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}