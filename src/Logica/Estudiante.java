package Logica;

import java.util.ArrayList;
import Datos.dArchivoBinario;
import Datos.daoEstudiante;

public class Estudiante extends Persona {
    private static final long serialVersionUID = 1L;
    private int idEstudiante;
    private String grado;

    public Estudiante() {
    }

    public Estudiante(int idEstudiante, String nombre, String apellido, String ci, String grado) {
        super(nombre, apellido, ci);
        this.idEstudiante = idEstudiante;
        this.grado = grado;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }

    @Override
    public String getTipoPersona() {
        return "Estudiante";
    }

    public boolean guardar() throws IllegalArgumentException {
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()
                || ci == null || ci.trim().isEmpty() || grado == null || grado.trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos del estudiante son obligatorios.");
        }
        daoEstudiante dao = new daoEstudiante();
        return dao.insertar(this);
    }

    public boolean actualizar() throws IllegalArgumentException {
        if (idEstudiante <= 0) {
            throw new IllegalArgumentException("Seleccione un estudiante valido para actualizar.");
        }
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()
                || ci == null || ci.trim().isEmpty() || grado == null || grado.trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos del estudiante son obligatorios.");
        }
        daoEstudiante dao = new daoEstudiante();
        return dao.actualizar(this);
    }

    public boolean eliminar(int id) {
        daoEstudiante dao = new daoEstudiante();
        return dao.eliminar(id);
    }

    public ArrayList<Estudiante> listar(String filtro) {
        daoEstudiante dao = new daoEstudiante();
        return dao.listar(filtro);
    }

    public ArrayList<Estudiante> listarPorGradoYFiltro(String texto, String grado) {
        daoEstudiante dao = new daoEstudiante();
        return dao.listarPorGradoYFiltro(texto, grado);
    }

    public boolean respaldarBinario() {
        daoEstudiante dao = new daoEstudiante();
        dArchivoBinario bin = new dArchivoBinario();
        return bin.guardarRespaldo("respaldo_estudiantes.dat", dao.listar(""));
    }

    public ArrayList<Estudiante> leerRespaldoBinario() {
        dArchivoBinario bin = new dArchivoBinario();
        return bin.leerRespaldo("respaldo_estudiantes.dat");
    }

    @Override
    public String toString() {
        return idEstudiante + " - " + nombre + " " + apellido;
    }
}