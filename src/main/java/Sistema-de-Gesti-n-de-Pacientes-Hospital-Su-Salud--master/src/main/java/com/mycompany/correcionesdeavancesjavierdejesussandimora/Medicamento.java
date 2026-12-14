package com.mycompany.correcionesdeavancesjavierdejesussandimora;
import java.sql.Timestamp;

/** Representa un medicamento prescrito durante una consulta. */
public class Medicamento {
    private Timestamp fechaPrescripcion;
    private String nombre;

    /** Construye el registro de un medicamento y su fecha de prescripción. */
    public Medicamento(Timestamp fechaPrescripcion, String nombre) {
        this.fechaPrescripcion = fechaPrescripcion; this.nombre = nombre;
    }
    /** @return fecha prescripcion */
    public Timestamp getFechaPrescripcion() { return fechaPrescripcion; }
    /** Asigna fecha prescripcion. */
    public void setFechaPrescripcion(Timestamp fechaPrescripcion) { this.fechaPrescripcion = fechaPrescripcion; }
    /** @return nombre */
    public String getNombre() { return nombre; }
    /** Asigna nombre. */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** Devuelve los datos de prescripción en texto. */
    @Override public String toString() {
        return "Fecha: " + fechaPrescripcion + " | Medicamento: " + nombre;
    }
}
