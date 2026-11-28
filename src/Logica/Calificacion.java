package Logica;

import java.util.ArrayList;
import Datos.dArchivoBoletin;
import Datos.daoCalificacion;

public class Calificacion {
    private int idCalificacion;
    private int idEstudiante;
    private int idMateria;
    private String periodo;
    private int nota1;
    private int nota2;
    private int nota3;
    private double promedio;
    private String nombreEstudiante;
    private String nombreMateria;

    public Calificacion() {
    }

    public void calcularPromedio() throws IllegalArgumentException {
        if (nota1 < 0 || nota1 > 100 || nota2 < 0 || nota2 > 100 || nota3 < 0 || nota3 > 100) {
            throw new IllegalArgumentException("Las notas deben estar en el rango de 0 a 100.");
        }
        this.promedio = Math.round(((nota1 + nota2 + nota3) / 3.0) * 100.0) / 100.0;
    }

    public String getEstado() {
        return promedio >= 51.0 ? "APROBADO" : "REPROBADO";
    }

    public boolean guardar() throws IllegalArgumentException {
        calcularPromedio();
        daoCalificacion dao = new daoCalificacion();
        return dao.insertar(this);
    }

    public boolean eliminar(int id) {
        daoCalificacion dao = new daoCalificacion();
        return dao.eliminar(id);
    }

    public ArrayList<Calificacion> listarTodas() {
        daoCalificacion dao = new daoCalificacion();
        return dao.listarTodas();
    }

    public ArrayList<Calificacion> obtenerBoletin(int idEst, String per) {
        daoCalificacion dao = new daoCalificacion();
        return dao.listarBoletin(idEst, per);
    }

    public boolean exportarBoletinTxt(String nombreArchivo, String contenido) {
        dArchivoBoletin archivo = new dArchivoBoletin();
        return archivo.exportarTexto(nombreArchivo, contenido);
    }

    public int getIdCalificacion() {
        return idCalificacion;
    }

    public void setIdCalificacion(int idCalificacion) {
        this.idCalificacion = idCalificacion;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public int getIdMateria() {
        return idMateria;
    }

    public void setIdMateria(int idMateria) {
        this.idMateria = idMateria;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public int getNota1() {
        return nota1;
    }

    public void setNota1(int nota1) {
        this.nota1 = nota1;
    }

    public int getNota2() {
        return nota2;
    }

    public void setNota2(int nota2) {
        this.nota2 = nota2;
    }

    public int getNota3() {
        return nota3;
    }

    public void setNota3(int nota3) {
        this.nota3 = nota3;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }
}