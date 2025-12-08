package com.jdbc.practice;

import java.sql.*;

public class PostgresConnectionTest {

	public static void main(String[] args) {
		final String url = "jdbc:postgresql://localhost:5432/JDBC-Practice";
		final String user = "postgres";
		final String pass = "****";
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection(url, user, pass);
			System.out.println("Connected Succesfully");
			con.close();
		}catch (  Exception e ) {
			e.printStackTrace();
		}

	}

}
