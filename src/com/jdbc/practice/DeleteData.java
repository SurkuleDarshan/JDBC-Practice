package com.jdbc.practice;

import java.sql.*;

public class DeleteData {

    public static void main(String[] args) {

        final String url = "jdbc:postgresql://localhost:5432/JDBC-Practice";
        final String user = "postgres";
        final String pass = "****";

        String sql = "DELETE FROM students WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1); // delete id = 1

            int rows = ps.executeUpdate();
            System.out.println(rows + " row deleted");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
