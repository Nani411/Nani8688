package jdbc;

import java.sql.*;
import java.util.Scanner;

public class alloperations {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/restaurant"; 
        String user = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("1. Insert Employee");
            System.out.println("2. Update Salary");
            System.out.println("3. Delete Employee");
            System.out.println("4. Display All Employees");
            System.out.print("Enter your choice (1-4): ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    String sql = "INSERT INTO employees (id, name, email, dept, salary) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(sql);
                    
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 
                    
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, email);
                    ps.setString(4, dept);
                    ps.setDouble(5, salary);

                    int rows = ps.executeUpdate();
                    System.out.println(rows + " employee inserted.");
                }

                case 2 -> {
                    String sql = "UPDATE employees SET salary = ? WHERE id = ?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter new salary: ");
                    double salary = sc.nextDouble();

                    ps.setDouble(1, salary);
                    ps.setInt(2, id);

                    int rows = ps.executeUpdate();
                    System.out.println(rows + " salary updated.");
                }

                case 3 -> {
                    String sql = "DELETE FROM employees WHERE id = ?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    System.out.print("Enter employee ID to delete: ");
                    int id = sc.nextInt();

                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();
                    System.out.println(rows + " employee deleted.");
                }

                case 4 -> {
                    String sql = "SELECT * FROM employees";
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery(sql);

                    System.out.println("\nID | Name | Email | Department | Salary");
                    System.out.println("---------------------------------------------");

                    while (rs.next()) {
                        System.out.printf("%d | %s | %s | %s | %.2f%n",
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("email"),
                                rs.getString("dept"),
                                rs.getDouble("salary"));
                    }
                }

                default -> System.out.println("Invalid option. Please enter 1 to 4.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
