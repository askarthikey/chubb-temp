package jdbcpro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LoadExample {
	public static void main(String[] args) throws SQLException{
		//type-4 driver
		String dataRetrieve = "select * from students"; 
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/chubbdb","root","askaskask");
		System.out.println("Connected "+connection);
		PreparedStatement ps = connection.prepareStatement(dataRetrieve);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getString("name")+" "+rs.getString("course"));
		}
	}
}
