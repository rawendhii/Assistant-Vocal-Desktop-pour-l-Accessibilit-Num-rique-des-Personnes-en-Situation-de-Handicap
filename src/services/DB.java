package services;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    private static final Path DB_PATH = Paths.get(
            System.getProperty("user.dir"),
            "db",
            "voiceassistant.db"
    );

    private static final String URL = "jdbc:sqlite:" + DB_PATH.toAbsolutePath();

    public static Connection getConnection() throws SQLException {
        try {
            Files.createDirectories(DB_PATH.getParent()); // creates /db if missing
        } catch (Exception e) {
            throw new SQLException("Cannot create db folder: " + DB_PATH.getParent(), e);
        }
        return DriverManager.getConnection(URL);
    }

    // Optional: for debugging
    public static String getDbFilePath() {
        return DB_PATH.toAbsolutePath().toString();
    }
}
