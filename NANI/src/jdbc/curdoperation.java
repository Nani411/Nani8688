package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class curdoperation {
	public static void main(String[] args) {
		 String url = "jdbc:mysql://localhost:3306/restaurant"; 
	        String user = "root";    
	        String password = "root"; 
	        try {  
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(url, user, password);   
	            Statement stat=con.createStatement();
	           String sql= "Insert into employees(id,name,email,dept,salary)values(9,'Swami','swami@example.com','IT',50003)";
	          int i= stat.executeUpdate(sql);
	          System.out.println(i);    

	        } catch (ClassNotFoundException e) {
	            
	            
	            e.printStackTrace();
	        }
	        catch(SQLException e) {
	        	e.printStackTrace();
	        }
	    }
	}


