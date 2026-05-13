package org.example;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class GestorConexion {

    private static Properties props = new Properties();
    static {
        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
            props.load(fis);
        } catch (Exception e) {
            System.out.println("No se pudo cargar el archivo de configuracion" );
        }
    }

    /* Devuelve  un objeto de la clase Connection con la informacion para conectar a la BD */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }

    public static boolean probarConexion() {

        System.out.println("Intentando conectar a MariaDB...");

        try(Connection conn = obtenerConexion()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Conexion establecida con exito");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error de conexion");
        }
        return false;

    }
}
