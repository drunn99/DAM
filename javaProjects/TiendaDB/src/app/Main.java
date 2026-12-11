package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import connection.DbConnection;

public class Main {

    public static void main(String[] args) throws SQLException {
        DbConnection dbConn = new DbConnection();
        try (Connection conn = dbConn.conectarBD()){
            System.out.println("Conectando a la base de datos " + conn.getCatalog());

        } catch (SQLException e) {
            System.out.println("Error de conexión " + e.getSQLState() + " | " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
