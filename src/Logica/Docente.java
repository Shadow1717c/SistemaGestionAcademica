package Logica;

import java.util.ArrayList;
import Datos.daoDocente;

public class Docente extends Persona {
    private static final long serialVersionUID = 1L;
    private int idDocente;
    private String especialidad;

    public Docente() {
    }

    public Docente(int idDocente, String nombre, String apellido, String ci, String especialidad) {
        super(nombre, apellido, ci);
        this.idDocente = idDocente;
        this.especialidad = especialidad;
    }

    public int getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(int idDocente) {
        this.idDocente = idDocente;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String getTipoPersona() {
        return "Docente";
    }

    public boolean guardar() throws IllegalArgumentException {
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()
                || ci == null || ci.trim().isEmpty() || especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos del docente son obligatorios.");
        }
        daoDocente dao = new daoDocente();
        return dao.insertar(this);
    }

    public boolean actualizar() throws IllegalArgumentException {
        if (idDocente <= 0) {
            throw new IllegalArgumentException("Seleccione un docente valido para actualizar.");
        }
        daoDocente dao = new daoDocente();
        return dao.actualizar(this);
    }

    public boolean eliminar(int id) {
        daoDocente dao = new daoDocente();
        return dao.eliminar(id);
    }

    public ArrayList<Docente> listar(String filtro) {
        daoDocente dao = new daoDocente();
        return dao.listar(filtro);
    }

    @Override
    public String toString() {
        return idDocente + " - " + nombre + " " + apellido;
    }
}