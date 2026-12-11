package com.db;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

//it uses factory pattern
// singleton Pattern
public class DBConnection {

	private static DBConnection instance;
	
	private String url;
	private String username;
	private String password;
	
	private DBConnection() {
		 var properties= new Properties();
		 
		 try {
			 var input= DBConnection.class.getResourceAsStream("/db.properties");
			 if(input == null ) {
				 throw new IllegalStateException("Properties file not found");
			 }
			 properties.load(input);
			 url= properties.getProperty("db.url");
			 username= properties.getProperty("db.username");
			 password= properties.getProperty("db.password");
			 if(url==null || username==null || password==null) {
				 throw new IllegalStateException("Missing configuration");
			 }
		 }catch (IOException e) {
			 throw new IllegalStateException("Unable to load db");
		}
	}
	public static synchronized DBConnection getInstance() {
		if(instance == null) {
			instance= new DBConnection();
		}
		return instance;
	}
	public Connection getConnection()throws SQLException{
		return DriverManager.getConnection(url,username,password);
	}
	
}
