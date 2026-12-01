package nl.dreamteam;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Database {

    public static Connection getConnection() throws SQLException {
        // Lege klasse maken
        Properties instellingen = new Properties();

        // Bestand openen en klasse ermee vullen
        try (FileInputStream invoer = new FileInputStream("db.properties")) {
            instellingen.load(invoer);
        } catch (IOException e) {
            throw new SQLException("db.properties niet gevonden. Kopieer db.properties.example naar db.properties.", e);
        }

        // Drie waarden opvragen
        String url = instellingen.getProperty("url");
        String user = instellingen.getProperty("user");
        String password = instellingen.getProperty("password");

        // Verbinding maken en teruggeven
        return DriverManager.getConnection(url, user, password);
    }
}