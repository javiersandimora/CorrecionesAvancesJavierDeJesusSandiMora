package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * 
 *
 * @author XSF 
 */
public class Queja {

    private String numeroFicha;
    private String nombrePaciente;
    private String cedula;
    private String motivo;
    private Date fechaHora;

    /** Constructor de Queja. */
    public Queja() {
    }

    /** Constructor de Queja. */
    public Queja(String numeroFicha, String nombrePaciente, String cedula, String motivo, Date fechaHora) {
        this.numeroFicha = numeroFicha;
        this.nombrePaciente = nombrePaciente;
        this.cedula = cedula;
        this.motivo = motivo;
        this.fechaHora = fechaHora;
    }

    /** @return numero ficha */
    public String getNumeroFicha() {
        return numeroFicha;
    }

    /** Asigna numero ficha. */
    public void setNumeroFicha(String numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    /** @return nombre paciente */
    public String getNombrePaciente() {
        return nombrePaciente;
    }

    /** Asigna nombre paciente. */
    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    /** @return cedula */
    public String getCedula() {
        return cedula;
    }

    /** Asigna cedula. */
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    /** @return motivo */
    public String getMotivo() {
        return motivo;
    }

    /** Asigna motivo. */
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    /** @return fecha hora */
    public Date getFechaHora() {
        return fechaHora;
    }

    /** Asigna fecha hora. */
    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    @Override
    public String toString() {
        String fecha = fechaHora == null ? "Sin fecha" : new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(fechaHora);
        return "Ficha # " + numeroFicha + " con cédula " + cedula
                + " abandona la cola sin ser atendido(a) a la fecha y hora " + fecha
                + " por el siguiente motivo: " + motivo;
    }
}
