package jdbcpro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertDemo{
	public static void main (String[] args) throws SQLException{
		//type-4 driver
		String dataInsert = "insert into students(name, course) values(?,?)"; 
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/chubbdb","root","askaskask");
		System.out.println("Connected "+connection);
		Scanner sc = new Scanner(System.in);
		String name=sc.next(),course= sc.next();
		PreparedStatement pst = connection.prepareStatement(dataInsert);
		pst.setString(1,name);
		pst.setString(2, course);
		int val = pst.executeUpdate();
		if(val>0) {
			System.out.println("User added");
		}
		sc.close();
	}
}
