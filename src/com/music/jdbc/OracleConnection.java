package com.music.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class OracleConnection {
	
	public static Connection getConeection() {
		Connection conn = null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "MUSIC","TOWN");
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return conn;
	}
	

}
