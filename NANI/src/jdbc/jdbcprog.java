package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcprog {
    public static void main(String[] args) {
       
        String url = "jdbc:mysql://localhost:3306/restaurant"; 
        String user = "root";    
        String password = "root"; 

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

           
            Connection con = DriverManager.getConnection(url, user, password);

           
            Statement stat=con.createStatement();
            displayEmployees(stat);

            
            

        } catch (ClassNotFoundException e) {
            
            
            e.printStackTrace();
        }
        catch(SQLException e) {
        	e.printStackTrace();
        }
    }

	private static void displayEmployees(Statement stat) throws SQLException {
		ResultSet res=stat.executeQuery("SELECT * FROM employees");
		while(res.next()) {
		System.out.println(res.getInt("id")+" , "+
		res.getString("name")+" , "+
		res.getString("email")+" , "+
		res.getString("dept")+" , "+
		res.getInt("salary"));
		}
	}
}
