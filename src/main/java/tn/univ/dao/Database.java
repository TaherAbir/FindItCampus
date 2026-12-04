package tn.univ.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:finditcampus.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initialize() {
        String sql = """
                CREATE TABLE IF NOT EXISTS objets (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nom TEXT NOT NULL,
                    categorie TEXT NOT NULL,
                    lieu TEXT NOT NULL,
                    dateDeclaration TEXT NOT NULL,
                    statut TEXT NOT NULL
                        CHECK(statut IN ('PERDU', 'TROUVE')),
                    description TEXT
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);
            System.out.println("Base de donnees initialisee.");

        } catch (SQLException e) {
            System.err.println("Erreur d'initialisation : " + e.getMessage());
        }
    }
}
