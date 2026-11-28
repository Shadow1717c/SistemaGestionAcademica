package Datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import Logica.Docente;

public class daoDocente {

    public boolean insertar(Docente doc) {
        String sql = "INSERT INTO docente (nombre, apellido, ci, especialidad) VALUES (?, ?, ?, ?)";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, doc.getNombre());
            ps.setString(2, doc.getApellido());
            ps.setString(3, doc.getCi());
            ps.setString(4, doc.getEspecialidad());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean actualizar(Docente doc) {
        String sql = "UPDATE docente SET nombre = ?, apellido = ?, ci = ?, especialidad = ? WHERE id_docente = ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, doc.getNombre());
            ps.setString(2, doc.getApellido());
            ps.setString(3, doc.getCi());
            ps.setString(4, doc.getEspecialidad());
            ps.setInt(5, doc.getIdDocente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public ArrayList<Docente> listar(String filtro) {
        ArrayList<Docente> lista = new ArrayList<>();
        String sql = "SELECT * FROM docente WHERE nombre LIKE ? OR apellido LIKE ? OR especialidad LIKE ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            String dato = "%" + filtro + "%";
            ps.setString(1, dato);
            ps.setString(2, dato);
            ps.setString(3, dato);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Docente doc = new Docente(
                    rs.getInt("id_docente"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("ci"),
                    rs.getString("especialidad")
                );
                lista.add(doc);
            }
        } catch (SQLException e) {
            return lista;
        }
        return lista;
    }

    public boolean eliminar(int idDocente) {
        String sql = "DELETE FROM docente WHERE id_docente = ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idDocente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}