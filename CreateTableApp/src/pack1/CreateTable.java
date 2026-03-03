package pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver class is loaded");
		String url= "jdbc:mysql://localhost:3306/Test";
		String uname = "root";
		String pwd = "123@CHAKRI";
		Connection conn = DriverManager.getConnection(url,uname,pwd);
		System.out.println("Connection is Established");
		Statement stmt = conn.createStatement();
		System.out.println("Ststement is Created");
		String query = "CREATE TABLE EMPLOYEE("
		+ "CUSTOMER_ID INT PRIMARY KEY,"
		+"CUSTOMER_NAME VARCHAR(30),"
		+"SALARY DOUBLE)";
		stmt.execute(query);
		System.out.println("Custom table is Created");
		stmt.close();
		conn.close();
		System.out.println("Close All the Resources");	
	}
}
