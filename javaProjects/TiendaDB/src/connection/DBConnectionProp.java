/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connection;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionProp {

    public static Connection conectarBD() throws SQLException {
        Properties p = getPropiedades();
        String url = p.getProperty("db.url");
        String usuario = p.getProperty("db.user");
        String clave = p.getProperty("db.password");
        return DriverManager.getConnection(url, usuario, clave);
    }

    private static Properties getPropiedades() {
        Properties p = new Properties();
        try (InputStream in = DbConnection.class.getResourceAsStream("/config.properties")) {
            if (in == null) {
                throw new IllegalStateException("No se encuentra config.properties");
            }
            p.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer config.properties", e);
        }
        return p;
    }





}