package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	static public Connection getConnection() {
	
		Connection c = null;
		
		//verify if the driver is deployed
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//System.out.println("driver is ok");
			
			String user = "root";
			String password = "";
			String url = "jdbc:mysql://localhost:3306/gestionbibliotheque";
			c=DriverManager.getConnection(url,user,password);
			//System.out.println("data bade is ok");


		}
		catch (ClassNotFoundException e) 
		{
			System.out.println("driver ... not ok");
		} 
		catch (SQLException e) {
			System.out.println("data base ... not ok");
		}
		
		return c;
	}
	
}
