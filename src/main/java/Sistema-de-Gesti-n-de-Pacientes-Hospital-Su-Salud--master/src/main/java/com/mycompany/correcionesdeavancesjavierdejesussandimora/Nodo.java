/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 *
 * @author vvictogo
 */
public class Nodo {

    private Pacientes paciente;
    private Nodo siguiente;

    /** Constructor de Nodo. */
    public Nodo() {
    }

    /** Constructor de Nodo. */
    public Nodo(Pacientes paciente) {
        this.paciente = paciente;
    }

    /** @return paciente */
    public Pacientes getPaciente() {
        return paciente;
    }

    /** @return siguiente */
    public Nodo getSiguiente() {
        return siguiente;
    }

    /** Asigna paciente. */
    public void setPaciente(Pacientes paciente) {
        this.paciente = paciente;
    }

    /** Asigna siguiente. */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

}
