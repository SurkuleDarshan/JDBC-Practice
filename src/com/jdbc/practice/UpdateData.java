package com.jdbc.practice;

import java.sql.*;

public class UpdateData {

    public static void main(String[] args) {

        final String url = "jdbc:postgresql://localhost:5432/JDBC-Practice";
        final String user = "postgres";
        final String pass = "****";

        String sql = "UPDATE students SET age = ? WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 25);  // new age
            ps.setInt(2, 1);   // id to update

            int rows = ps.executeUpdate();
            System.out.println(rows + " row updated");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
