package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DatabaseManager {

    private static final String URL = "jdbc:mysql://localhost:3306/sensordb";
    private static final String USER = "root";
    private static final String PASSWORD = "12345678@";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            return null;
        }
    }

    public static void storeTemperature(double temp) {
        String query = "INSERT INTO temperature_logs(value) VALUES (?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setDouble(1, temp);
            stmt.executeUpdate();
            System.out.println("[MySQL] Temperature logged: " + temp);

        } catch (Exception e) {
            System.out.println("Failed to insert data!");
            e.printStackTrace();
        }
    }
}