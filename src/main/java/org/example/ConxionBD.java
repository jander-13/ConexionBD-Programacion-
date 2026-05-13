package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConxionBD {

    // Configuracion para la conexion
//    private static final String URL = "jdbc:mariadb://localhost:3307/empleadosprogramacion";
//    private static final String USER = "root";
//    private static final String PASSWORD = "10022006Jrc";


    public static void main(String[] args) {

        if (probarConexion()) {
            System.out.println("Funciona");
        } else {
            System.out.println("NO funciona");
        }

        if (insertarEmpleado("Javi-sempai")){
            System.out.println("Empleado añadido con exito");
        }

        if (eliminarEmpleados("Javi-sempai")){
            System.out.println("Empleado eliminado con exito");
        }

        if (modificarEmpleados("Eydan-kun", "Eydan-sama") > 0 ){
            System.out.println("Empleado modificado con exito");
        }

        int filas = modificarEmpleados("Eydan-sama2", "Eydan-sama");
        System.out.println(filas + " filas actualizadas");

        System.out.println("\n------LISTA DE TODOS LOS EMPLEADOS DE LA EMPRESA------");
        List<String> ListaEmpleados = obtenerTodosLosEmpleados();
        for (String s : ListaEmpleados) {
            System.out.println("Empleado: " + s);
        }

        System.out.println("\n------LISTA DE EMPLEADOS DE LA EMPRESA------");
        List<String> ListaEmpleados2 = obtenerEmpleados("Eydan-sama");
        for (String s : ListaEmpleados2) {
            System.out.println("Empleado: " + s);
        }
    /*
        Scanner sc = new Scanner(System.in);

        System.out.println("----- Registro de empleados -----");
        System.out.println("Introduce el nombre del empleado:");
        String nombreEmpleado = sc.nextLine();

        String sql = "INSERT INTO Empleados (nombre) VALUES (?)";

        // Usamos try-with-resources para que la conexión y el sistema se cierre automáticamente
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Aqui es donde sucede lo interesante
            pstmt.setString(1, nombreEmpleado); // Sustituimos el '?' por la variable nombreEmpleado

            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0){
                System.out.println("Empleado añadido con éxito!");

            }

        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos");
        }

*/
    }

    public static boolean probarConexion() {
        return GestorConexion.probarConexion();
    }

    public static boolean insertarEmpleado(String nombreEmpleado) {
        String sql = "INSERT INTO Empleados (nombre) VALUES (?)";

        try (Connection conn  = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1, nombreEmpleado);

            // Ejecutamos la insercion
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return true;
            }

        } catch (SQLException e){
            System.out.println("Error en la base de datos");
        }
        return false;

    }

    public static boolean eliminarEmpleados (String nombreEmpleado) {
        String sql = "DELETE FROM Empleados WHERE nombre = ?";

        try (Connection conn  = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1, nombreEmpleado);

            // Ejecutamos la eliminacion
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return true;
            }

        } catch (SQLException e){
            System.out.println("Error en la base de datos");
        }
        return false;
    }

    public static int modificarEmpleados (String nombreEmpleado, String nuevoNombre) {
        String sql = "UPDATE Empleados SET nombre = ? WHERE nombre = ?";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1, nuevoNombre);
            pstmt.setString(2, nombreEmpleado);

            // Ejecutamos la modificacion
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return filasActualizadas;
            }

        } catch (SQLException e){
            System.out.println("Error en la base de datos");
        }
        return 0;
    }

    public static List<String> obtenerTodosLosEmpleados() {
        String sql = "SELECT nombre FROM Empleados";

        List<String> listaEmpleados = new ArrayList<>();

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {

            // Recprremos el ResultSet que hemos obtenido de la base de datos
            while (rs.next()) {
                listaEmpleados.add(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.out.println("Error al recuperar la lista de empleados" + e.getMessage());

        }
        return listaEmpleados;
    }

    public static List<String> obtenerEmpleados (String nombreEmpleado) {
        String sql = "SELECT nombre FROM empleados WHERE nombre = ?";

        List<String> listaEmpleados2 = new ArrayList<>();

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombreEmpleado);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    listaEmpleados2.add(rs.getString("nombre"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al recuperar la lista de empleados" + e.getMessage());

        }
        return listaEmpleados2;
    }




}
