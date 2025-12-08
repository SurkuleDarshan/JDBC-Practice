package com.jdbc.practice;

import java.sql.*;

public class InsertData {

	public static void main(String[] args) {
		 final String url = "jdbc:postgresql://localhost:5432/JDBC-Practice";
	        final String user = "postgres";
	        final String pass = "****";

	        String sql = "INSERT INTO students (name, age, email, phone) VALUES (?, ?, ?, ?)";

	        try {
	            Class.forName("org.postgresql.Driver");
	            Connection con = DriverManager.getConnection(url, user, pass);

	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, "Test User");
	            ps.setInt(2, 21);
	            ps.setString(3, "testuser@gmail.com");
	            ps.setString(4, "9999999999");

	            int rows = ps.executeUpdate();
	            System.out.println(rows + " row inserted");

	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	}

}
