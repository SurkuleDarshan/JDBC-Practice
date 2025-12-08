package com.jdbc.practice;

import java.sql.*;

public class FetchData {

    public static void main(String[] args) {

        final String url = "jdbc:postgresql://localhost:5432/JDBC-Practice";
        final String user = "postgres";
        final String pass = "****";

        String sql = "SELECT * FROM students";

        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("phone")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
