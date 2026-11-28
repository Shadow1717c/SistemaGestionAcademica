package Logica;

import java.util.ArrayList;
import Datos.daoMateria;

public class Materia {
    private int idMateria;
    private String codigo;
    private String nombre;
    private int idDocente;
    private String nombreDocente;

    public Materia() {
    }

    public Materia(int idMateria, String codigo, String nombre, int idDocente, String nombreDocente) {
        this.idMateria = idMateria;
        this.codigo = codigo;
        this.nombre = nombre;
        this.idDocente = idDocente;
        this.nombreDocente = nombreDocente;
    }

    public int getIdMateria() {
        return idMateria;
    }

    public void setIdMateria(int idMateria) {
        this.idMateria = idMateria;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(int idDocente) {
        this.idDocente = idDocente;
    }

    public String getNombreDocente() {
        return nombreDocente;
    }

    public void setNombreDocente(String nombreDocente) {
        this.nombreDocente = nombreDocente;
    }

    public boolean guardar() throws IllegalArgumentException {
        if (codigo == null || codigo.trim().isEmpty() || nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo y nombre de la materia son obligatorios.");
        }
        daoMateria dao = new daoMateria();
        return dao.insertar(this);
    }

    public boolean eliminar(int id) {
        daoMateria dao = new daoMateria();
        return dao.eliminar(id);
    }

    public ArrayList<Materia> listar() {
        daoMateria dao = new daoMateria();
        return dao.listar();
    }

    @Override
    public String toString() {
        return idMateria + " - " + codigo + " " + nombre;
    }
}