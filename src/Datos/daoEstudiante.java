package Datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import Logica.Estudiante;

public class daoEstudiante {

    public boolean insertar(Estudiante est) {
        String sql = "INSERT INTO estudiante (nombre, apellido, ci, grado) VALUES (?, ?, ?, ?)";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, est.getNombre());
            ps.setString(2, est.getApellido());
            ps.setString(3, est.getCi());
            ps.setString(4, est.getGrado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean actualizar(Estudiante est) {
        String sql = "UPDATE estudiante SET nombre = ?, apellido = ?, ci = ?, grado = ? WHERE id_estudiante = ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, est.getNombre());
            ps.setString(2, est.getApellido());
            ps.setString(3, est.getCi());
            ps.setString(4, est.getGrado());
            ps.setInt(5, est.getIdEstudiante());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public ArrayList<Estudiante> listar(String filtro) {
        return listarPorGradoYFiltro(filtro, "");
    }

    public ArrayList<Estudiante> listarPorGradoYFiltro(String texto, String grado) {
        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiante "
                   + "WHERE (nombre LIKE ? OR apellido LIKE ? OR ci LIKE ?) "
                   + "AND (? = '' OR grado = ?) "
                   + "ORDER BY grado, apellido";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            String dato = "%" + texto + "%";
            ps.setString(1, dato);
            ps.setString(2, dato);
            ps.setString(3, dato);
            ps.setString(4, grado);
            ps.setString(5, grado);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Estudiante est = new Estudiante(
                    rs.getInt("id_estudiante"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("ci"),
                    rs.getString("grado")
                );
                lista.add(est);
            }
        } catch (SQLException e) {
            return lista;
        }
        return lista;
    }

    public boolean eliminar(int idEstudiante) {
        String sql = "DELETE FROM estudiante WHERE id_estudiante = ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}