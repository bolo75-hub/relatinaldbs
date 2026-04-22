package relationaldbs.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgreConnectionTest {
	private final static String postgresqlURL = 
			"jdbc:postgresql://localhost:5435/mydatabase";
	private final static String postgresqlUsername = 
			"myuser";
	private final static String postgresqlPassword = 
			"mypassword";
	public static void main(String[] args) {
		Connection postsqlConn;
		try {
			postsqlConn = DriverManager.getConnection(postgresqlURL, postgresqlUsername, postgresqlPassword);
			System.out.println("the address of the postgre sql connection object is " + postsqlConn);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}
}
