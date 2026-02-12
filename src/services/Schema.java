package services;

import java.sql.Connection;
import java.sql.Statement;

public class Schema {
    public static void init() {
        System.out.println("DB file path = " + DB.getDbFilePath());

        try (Connection c = DB.getConnection(); Statement st = c.createStatement()) {
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    full_name TEXT NOT NULL,
                    email TEXT NOT NULL UNIQUE,
                    role TEXT NOT NULL
                )
            """);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
