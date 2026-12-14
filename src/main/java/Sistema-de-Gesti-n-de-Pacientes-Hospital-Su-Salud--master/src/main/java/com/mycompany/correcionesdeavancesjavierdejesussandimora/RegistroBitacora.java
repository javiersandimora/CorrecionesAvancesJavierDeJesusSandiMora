/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.correcionesdeavancesjavierdejesussandimora;
import java.sql.Timestamp;

/**
 *
 * @author vvictogo
 */
public class RegistroBitacora {
    private String numeroFicha;
    private String cedula;
    private String nombrePaciente;
    private Timestamp fechaLlegada;
    private Timestamp fechaAtencion;

    /**
     * @param numeroFicha ficha del paciente
     * @param cedula cedula del paciente
     * @param nombrePaciente nombre del paciente
     * @param fechaLlegada hora en que saco la ficha
     * @param fechaAtencion hora en que fue atendido
     */
    public RegistroBitacora(String numeroFicha, String cedula, String nombrePaciente,
            Timestamp fechaLlegada, Timestamp fechaAtencion) {
        this.numeroFicha = numeroFicha;
        this.cedula = cedula;
        this.nombrePaciente = nombrePaciente;
        this.fechaLlegada = fechaLlegada;
        this.fechaAtencion = fechaAtencion;
    }

    /** @return numero ficha */
    public String getNumeroFicha() { return numeroFicha; }
    /** Asigna numero ficha. */
    public void setNumeroFicha(String numeroFicha) { this.numeroFicha = numeroFicha; }
    /** @return cédula del paciente */
    public String getCedula() { return cedula; }
    /** Asigna cedula. */
    public void setCedula(String cedula) { this.cedula = cedula; }
    /** @return nombre paciente */
    public String getNombrePaciente() { return nombrePaciente; }
    /** Asigna nombre paciente. */
    public void setNombrePaciente(String nombrePaciente) { this.nombrePaciente = nombrePaciente; }
    /** @return fecha llegada */
    public Timestamp getFechaLlegada() { return fechaLlegada; }
    /** Asigna fecha llegada. */
    public void setFechaLlegada(Timestamp fechaLlegada) { this.fechaLlegada = fechaLlegada; }
    /** @return fecha atencion */
    public Timestamp getFechaAtencion() { return fechaAtencion; }
    /** Asigna fecha atencion. */
    public void setFechaAtencion(Timestamp fechaAtencion) { this.fechaAtencion = fechaAtencion; }

    /** @return segundos que espero el paciente */
    public long getSegundosEspera() {
        return (fechaAtencion.getTime() - fechaLlegada.getTime()) / 1000;
    }

    /**
     * Color segun tiempo de espera: verde hasta 30 s,
     * amarillo de 31 a 59 s, rojo 60 s o mas.
     * @return codigo de color ANSI
     */
    public String getColor() {
        long s = getSegundosEspera();
        if (s <= 30) {
            return "\u001B[32m"; // verde
        } else if (s < 60) {
            return "\u001B[33m"; // amarillo
        } else {
            return "\u001B[31m"; // rojo
        }
    }

    @Override
    public String toString() {
        return "Ficha: " + numeroFicha + " | Cedula: " + cedula + " | Nombre: " + nombrePaciente
                + " | Llegada: " + fechaLlegada + " | Atencion: " + fechaAtencion
                + " | Espera: " + getSegundosEspera() + " s";
    }
    
}
