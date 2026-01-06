package co.istad.jdbc;

import co.istad.jdbc.config.DatabaseConfig;

import java.sql.*;

public class JdbcApp {
    public static void main(String[] args) {

        DatabaseConfig.init();

        try(Statement stmt = DatabaseConfig.getConn().createStatement()) {
            ResultSet rs = stmt.executeQuery("""
                    SELECT * FROM products
                    """);
            while (rs.next()){
                System.out.println(rs.getInt("id"));
                System.out.println(rs.getString("code"));
                System.out.println(rs.getString("name"));
                System.out.println(rs.getDouble("price"));
                System.out.println(rs.getInt("id"));
                System.out.println(rs.getBoolean("status"));
                System.out.println("--------------------------");
            }
            DatabaseConfig.getConn().close();

        } catch (SQLException e) {
            throw new RuntimeException("Database not found");
        }
    }
}
