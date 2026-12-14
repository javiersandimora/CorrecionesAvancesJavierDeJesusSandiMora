package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Nodo auxiliar enlazado para contabilizar diagnósticos sin arreglos ni mapas. */
public class NodoFrecuencia {
    private String diagnostico;
    private int cantidad;
    private NodoFrecuencia siguiente;

    /** Constructor de NodoFrecuencia. */
    public NodoFrecuencia(String diagnostico) {
        this.diagnostico = diagnostico;
        this.cantidad = 1;
    }
    /** @return diagnostico */
    public String getDiagnostico() { return diagnostico; }
    /** Asigna diagnostico. */
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
    /** @return cantidad */
    public int getCantidad() { return cantidad; }
    /** Asigna cantidad. */
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    /** @return siguiente */
    public NodoFrecuencia getSiguiente() { return siguiente; }
    /** Asigna siguiente. */
    public void setSiguiente(NodoFrecuencia siguiente) { this.siguiente = siguiente; }
    /** Suma un caso al diagnostico. */
    public void incrementar() { cantidad++; }
}
