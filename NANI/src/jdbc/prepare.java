package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class prepare {
    private final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/restaurant";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            String sql = "SELECT * FROM employees WHERE dept = ?";
            PreparedStatement pstmt = con.prepareStatement(sql);

            System.out.print("Enter the dept: ");
            String dept = sc.next();
            pstmt.setString(1, dept);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " , " +
                    rs.getString("name") + " , " +
                    rs.getString("email") + " , " +
                    rs.getString("dept") + " , " +
                    rs.getInt("salary")
                );
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
