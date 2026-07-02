package com.tj.connection;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;

    // Credentials are no longer hardcoded. They are loaded from config/db.properties,
    // which is NOT committed to version control (see .gitignore).
    // Copy config/db.properties.example to config/db.properties and fill in your own values.
    private static final String CONFIG_PATH = "config/db.properties";

    private DatabaseConnection() {
        Properties props = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_PATH)) {
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException(
                "Could not load " + CONFIG_PATH + ". Copy config/db.properties.example to "
                + "config/db.properties and set your own database credentials.", e);
        }

        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");

        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to connect to the database.");
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public void connectToDatabase() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
