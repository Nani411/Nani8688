package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class createstatement {
    private final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/restaurant";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            String updateSql = "UPDATE employees SET salary = salary + ? WHERE dept = ?";
            PreparedStatement pstmt = con.prepareStatement(updateSql);

            System.out.print("Enter the dept: ");
            String dept = sc.next();

            System.out.print("Enter the salary hike: ");
            int inc = sc.nextInt();

            pstmt.setInt(1, inc);
            pstmt.setString(2, dept);

            int i = pstmt.executeUpdate();
            System.out.println("Salaries updated for " + i + " employee(s) in department " + dept);


        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
