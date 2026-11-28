package Datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import Logica.Calificacion;

public class daoCalificacion {

    public boolean insertar(Calificacion cal) {
        String sql = "INSERT INTO calificacion (id_estudiante, id_materia, periodo, nota1, nota2, nota3, promedio) VALUES (?, ?, ?, ?, ?, ?, ?)";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, cal.getIdEstudiante());
            ps.setInt(2, cal.getIdMateria());
            ps.setString(3, cal.getPeriodo());
            ps.setInt(4, cal.getNota1());
            ps.setInt(5, cal.getNota2());
            ps.setInt(6, cal.getNota3());
            ps.setDouble(7, cal.getPromedio());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean eliminar(int idCalificacion) {
        String sql = "DELETE FROM calificacion WHERE id_calificacion = ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idCalificacion);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public ArrayList<Calificacion> listarTodas() {
        ArrayList<Calificacion> lista = new ArrayList<>();
        String sql = "SELECT c.*, CONCAT(e.nombre, ' ', e.apellido) AS nom_est, m.nombre AS nom_mat "
                   + "FROM calificacion c "
                   + "INNER JOIN estudiante e ON c.id_estudiante = e.id_estudiante "
                   + "INNER JOIN materia m ON c.id_materia = m.id_materia";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Calificacion cal = new Calificacion();
                cal.setIdCalificacion(rs.getInt("id_calificacion"));
                cal.setIdEstudiante(rs.getInt("id_estudiante"));
                cal.setIdMateria(rs.getInt("id_materia"));
                cal.setPeriodo(rs.getString("periodo"));
                cal.setNota1(rs.getInt("nota1"));
                cal.setNota2(rs.getInt("nota2"));
                cal.setNota3(rs.getInt("nota3"));
                cal.setPromedio(rs.getDouble("promedio"));
                cal.setNombreEstudiante(rs.getString("nom_est"));
                cal.setNombreMateria(rs.getString("nom_mat"));
                lista.add(cal);
            }
        } catch (SQLException e) {
            return lista;
        }
        return lista;
    }

    public ArrayList<Calificacion> listarBoletin(int idEstudiante, String periodo) {
        ArrayList<Calificacion> lista = new ArrayList<>();
        String sql = "SELECT c.*, CONCAT(e.nombre, ' ', e.apellido) AS nom_est, m.nombre AS nom_mat "
                   + "FROM calificacion c "
                   + "INNER JOIN estudiante e ON c.id_estudiante = e.id_estudiante "
                   + "INNER JOIN materia m ON c.id_materia = m.id_materia "
                   + "WHERE c.id_estudiante = ? AND c.periodo = ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ps.setString(2, periodo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Calificacion cal = new Calificacion();
                cal.setIdCalificacion(rs.getInt("id_calificacion"));
                cal.setIdEstudiante(rs.getInt("id_estudiante"));
                cal.setIdMateria(rs.getInt("id_materia"));
                cal.setPeriodo(rs.getString("periodo"));
                cal.setNota1(rs.getInt("nota1"));
                cal.setNota2(rs.getInt("nota2"));
                cal.setNota3(rs.getInt("nota3"));
                cal.setPromedio(rs.getDouble("promedio"));
                cal.setNombreEstudiante(rs.getString("nom_est"));
                cal.setNombreMateria(rs.getString("nom_mat"));
                lista.add(cal);
            }
        } catch (SQLException e) {
            return lista;
        }
        return lista;
    }
}