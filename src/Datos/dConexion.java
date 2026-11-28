package Datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dConexion {
    private static final String URL = "jdbc:mysql://localhost:3306/db_colegio";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";
    private Connection con = null;

    public Connection conectar() {
        try {
            con = DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            System.err.println("Error en conexion: " + e.getMessage());
        }
        return con;
    }

    public void desconectar() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar conexion: " + e.getMessage());
        }
    }
}