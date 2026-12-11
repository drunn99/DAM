package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/tienda";
    private static final String USER = "root";
    private static final String PWD = "";

    public Connection conectarBD() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PWD);
            System.out.println("Conexión establecida correctamente");
            return conn;
        } catch (SQLException e) {
            System.err.println("Error conectando a la Base de Datos: " + e.getMessage());
            throw new SQLException("No se pudo conectar a la BD", e);
        }
    }

    public void desconectarBD(Connection conn) throws SQLException {
        if(conn != null){
            try {
                if(!conn.isClosed()){
                    conn.close();
                }
            } catch (SQLException e){
                throw new SQLException("No se pudo cerrar la conexión SQL: " + e.getMessage());
            }
        }

    }
}
