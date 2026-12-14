package com.mycompany.correcionesdeavancesjavierdejesussandimora;
import java.sql.Timestamp;

/** Registra una cita médica dentro del expediente de un paciente. */
public class Cita {
    private Timestamp fecha;
    private String doctor;
    private String diagnostico;

    /** Construye una cita con fecha, médico y diagnóstico. */
    public Cita(Timestamp fecha, String doctor, String diagnostico) {
        this.fecha = fecha; this.doctor = doctor; this.diagnostico = diagnostico;
    }
    /** @return fecha */
    public Timestamp getFecha() { return fecha; }
    /** Asigna fecha. */
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }
    /** @return doctor */
    public String getDoctor() { return doctor; }
    /** Asigna doctor. */
    public void setDoctor(String doctor) { this.doctor = doctor; }
    /** @return diagnostico */
    public String getDiagnostico() { return diagnostico; }
    /** Asigna diagnostico. */
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    /** Devuelve una representación legible de la cita. */
    @Override public String toString() {
        return "Fecha: " + fecha + " | Doctor: " + doctor + " | Diagnóstico: " + diagnostico;
    }
}
