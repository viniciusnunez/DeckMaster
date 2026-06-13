package br.com.deckmaster.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    
    // MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/db_deckmaster";
    private static final String USER = "root";       
    private static final String PASSWORD = "";       
    public static Connection getConnection() throws SQLException {
        try {
            // banco de dados que vou usar
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não foi encontrado no projeto!", e);
        }
    }
}
