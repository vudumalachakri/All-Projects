package pack1;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CreateRows {

	public static void main(String[] args) {
		//Connection conn=null;
	    //java.sql.Statement stmt =null;
		try {
		String url= "jdbc:mysql://localhost:3306/test";
		String uname = "root";
		String pwd = "123@CHAKRI";
		Connection conn = DriverManager.getConnection(url,uname,pwd);
		System.out.println("Connection is Established");
		Statement stmt =  conn.createStatement();
		System.out.println("Statement is Created");
		String query ="INSERT INTO EMPLOYEE VALUES"
				+"(101,'JOHN','5000'),"
				+"(102,'ABRAM','6000'),"
				+"(103,'SIMON','7000')";
		int count = stmt.executeUpdate(query);
		System.out.println("rows inserted:"+ count);
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		finally {
			try {
				if(stmt!=null) {
					stmt.close();
					System.out.println("Statement is Closed");
				}
				if(conn!=null) {
					conn.close();
					System.out.println("Connection is Closed");
				}
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}

	}

}
