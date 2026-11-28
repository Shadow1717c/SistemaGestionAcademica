package Datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import Logica.Materia;

public class daoMateria {

    public boolean insertar(Materia mat) {
        String sql = "INSERT INTO materia (codigo, nombre, id_docente) VALUES (?, ?, ?)";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, mat.getCodigo());
            ps.setString(2, mat.getNombre());
            ps.setInt(3, mat.getIdDocente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public ArrayList<Materia> listar() {
        ArrayList<Materia> lista = new ArrayList<>();
        String sql = "SELECT m.id_materia, m.codigo, m.nombre, m.id_docente, "
                   + "CONCAT(d.nombre, ' ', d.apellido) AS nombre_docente "
                   + "FROM materia m LEFT JOIN docente d ON m.id_docente = d.id_docente";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String docNombre = rs.getString("nombre_docente");
                if (docNombre == null) {
                    docNombre = "Sin asignar";
                }
                Materia mat = new Materia(
                    rs.getInt("id_materia"),
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getInt("id_docente"),
                    docNombre
                );
                lista.add(mat);
            }
        } catch (SQLException e) {
            return lista;
        }
        return lista;
    }

    public boolean eliminar(int idMateria) {
        String sql = "DELETE FROM materia WHERE id_materia = ?";
        dConexion con = new dConexion();
        try (Connection c = con.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idMateria);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}