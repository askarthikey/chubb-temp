package jdbcpro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionTest {
	public static void main(String[] args) throws SQLException{
		//type-4 driver
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/chubbdb","root","askaskask");
		System.out.println("Connected "+connection);
	}
}
