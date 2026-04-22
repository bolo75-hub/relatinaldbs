package relationaldbs.test;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * generated id auto generated id CREATE TABLE employees ( employee_id INT
 * AUTO_INCREMENT PRIMARY KEY, first_name VARCHAR(50), last_name VARCHAR(50),
 * ... );
 * 
 * @author mpeng
 * @author Manolo Jan 21, 2026
 */
public class DBConnectionTest {
	// jdbc: java database connectivity
	// The direction of the database that we are going to connect
	private final static String mysqlURL = "jdbc:mysql://localhost:3306/test";
	private final static String postgresqlURL = "jdbc:postgresql://localhost:5432/mydatabase";
	private final static String postgresqlUsername = "myuser";
	private final static String postgresqlPassword = "mypassword";
	// "jdbc:postgresql://192.168.1.170:5432/sample?ssl=true";
	// "jdbc:postgresql://192.168.1.170:5432/sample?ssl=true";
	// The user name used to connect to the database
	private final static String username = "root";
	// The password required to connect
	private final static String password = "2025Cve";
	// DriverManager class is used to manage different drivers for relational
	// database

	public static void main(String[] args) {
		try {
			// Obtain a object of class "Connection" which represents
			// a connection between our application and the database
			Connection conn = DriverManager.getConnection(mysqlURL, username, password);
			Connection postsqlConn = DriverManager.getConnection(postgresqlURL, postgresqlUsername, postgresqlPassword);
			System.out.println("the address of the connection object is " + conn);
			System.out.println("the address of the postgre sql connection object is " + postsqlConn);

			createDatabase(conn);

			// eliminate the user table
			String dropTableSQL = "drop table if exists users";
			PreparedStatement ps = conn.prepareStatement(dropTableSQL);
			ps.executeUpdate();
			ps.close();

			ps = postsqlConn.prepareStatement(dropTableSQL);
			ps.executeUpdate();
			ps.close();

			// table creation sql
			String createTableSQL = "create table if not exists users(id int auto_increment, username VARCHAR(255), psw VARCHAR(255), isVIP TINYINT(1), balance FLOAT, PRIMARY KEY (id))";
			String createTableSQLPostgre = "create table if not exists users(id serial, username VARCHAR(255), psw VARCHAR(255), isVIP boolean, balance FLOAT, PRIMARY KEY (id))";

			ps = conn.prepareStatement(createTableSQL);
			ps.executeUpdate();
			ps.close();

			ps = postsqlConn.prepareStatement(createTableSQLPostgre);
			ps.executeUpdate();
			ps.close();

			// insert sql
			String insertSQL = "insert into users(username, psw, isVIP, balance) values('Manolo','12343', 1, 234.3), ('Alejandro', '123', 1, 234.3)";

			String insertSQLPostgre = "insert into users(username, psw, isVIP, balance) values('Manolo','12343', true, 234.3), ('Alejandro', '123', false, 234.3), ('Alejandro', '123', false, 234.3)";

			ps = conn.prepareStatement(insertSQL);
			System.out.println(ps.executeUpdate());
			ps.close();

			ps = postsqlConn.prepareStatement(insertSQLPostgre);
			System.out.println(ps.executeUpdate());
			ps.close();

			selectByName(conn, ps, "Manolo");

			deleteByName(ps, postsqlConn, "Alejandro");
			deleteByName(ps, postsqlConn, "Pablo");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private static void selectByName(Connection con, PreparedStatement ps, String name) throws SQLException {
		// select psw, isVIP from users where username = 'Manolo';
		String selectSQL = "select * from users where username = " + name;
		ps = con.prepareStatement(selectSQL);
		System.out.println(ps.executeUpdate());
		// We use the "next()" to check if we have reached the end of the result set
		// If we receive true, then there is more data
		// rs.next();
		// We can use a series of "getXXXX" methods to access each column of
		// each row of data
		try (ResultSet rs = ps.getResultSet();) {
			if (rs.next()) {
				System.out.println(rs.getString("username"));
				System.out.println(rs.getString("psw"));
				System.out.println(rs.getBoolean("isVIP"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		ps.close();
	}

	private static void deleteByName(PreparedStatement ps, Connection con, String name) throws SQLException {
		// delete sql
		String deleteSQL = "DELETE FROM users WHERE username = " + name;
		ps = con.prepareStatement(deleteSQL);
		System.out.println(ps.executeUpdate());
		ps.close();
	}

	private static void createDatabase(Connection conn) {
		try {
			// This one is for postgresql
			// "CREATE DATABASE happylearning";
			// A sql for creating a new database if it not exists
			// The following sql is used for mysql
			String dbCreationSQL = "CREATE DATABASE IF NOT EXISTS testDB";
			// This one is for postgresql
			// "CREATE DATABASE happylearning";
			PreparedStatement ps = conn.prepareStatement(dbCreationSQL);
			// ps.execute();
			ps.executeUpdate();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
