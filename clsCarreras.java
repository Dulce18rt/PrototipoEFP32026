/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador.Carreras;

import java.util.logging.Logger;

/**
 *
 * @author Jorge Reyes
 */
public class clsCarreras {
    private int codigo_carrera;
    private String nombre_carrera;
    private int codigo_facultad;
    private String estatus_carrera;

    @Override
    public String toString() {
        return "clsCarreras{" + "codigo_carrera=" + codigo_carrera + ", nombre_carrera=" + nombre_carrera + ", codigo_facultad=" + codigo_facultad + ", estatus_carrera=" + estatus_carrera + '}';
    }

    public clsCarreras(int codigo_carrera) {
        this.codigo_carrera = codigo_carrera;
    }

    public clsCarreras(int codigo_carrera, String nombre_carrera) {
        this.codigo_carrera = codigo_carrera;
        this.nombre_carrera = nombre_carrera;
    }

    public clsCarreras(int codigo_carrera, String nombre_carrera, int codigo_facultad) {
        this.codigo_carrera = codigo_carrera;
        this.nombre_carrera = nombre_carrera;
        this.codigo_facultad = codigo_facultad;
    }

    public void setCodigo_carrera(int codigo_carrera) {
        this.codigo_carrera = codigo_carrera;
    }

    public void setNombre_carrera(String nombre_carrera) {
        this.nombre_carrera = nombre_carrera;
    }

    public void setCodigo_facultad(int codigo_facultad) {
        this.codigo_facultad = codigo_facultad;
    }

    public void setEstatus_carrera(String estatus_carrera) {
        this.estatus_carrera = estatus_carrera;
    }
    private static final Logger LOG = Logger.getLogger(clsCarreras.class.getName());

    public int getCodigo_carrera() {
        return codigo_carrera;
    }

    public String getNombre_carrera() {
        return nombre_carrera;
    }

    public int getCodigo_facultad() {
        return codigo_facultad;
    }

    public String getEstatus_carrera() {
        return estatus_carrera;
    }

    public clsCarreras(int codigo_carrera, String nombre_carrera, int codigo_facultad, String estatus_carrera) {
        this.codigo_carrera = codigo_carrera;
        this.nombre_carrera = nombre_carrera;
        this.codigo_facultad = codigo_facultad;
        this.estatus_carrera = estatus_carrera;
    }
    
}
