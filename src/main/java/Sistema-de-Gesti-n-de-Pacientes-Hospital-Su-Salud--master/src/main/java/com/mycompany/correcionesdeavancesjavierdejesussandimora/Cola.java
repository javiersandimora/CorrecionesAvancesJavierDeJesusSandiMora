/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 *
 * @author vvictogo
 */
public class Cola {
    private Nodo frente; // Referencia que apunta al primer elemento de la cola
    private Nodo fin; 

    /** Constructor de Cola. */
    public Cola() {
        this.frente = null;
        this.fin=null;


    }

    /** @return frente */
    public Nodo getFrente() {
        return frente;
    }

    /** @return fin */
    public Nodo getFin() {
        return fin;
    }


    /**
     * Agrega un paciente al final de la cola.
     * @param paciente paciente a encolar
     */
    public void encolar (Pacientes paciente){

        Nodo nuevoNodo =  new Nodo(paciente);
        if (this.fin !=null){

            this.fin.setSiguiente(nuevoNodo);
        }
        fin = nuevoNodo;

        if (this.estaVacia()){
            this.frente = nuevoNodo;
        }
    }

    /**
     * Retira el paciente del frente.
     * @return paciente retirado
     * @throws Exception si la cola esta vacia
     */
    public Pacientes desencolar() throws Exception{



        if (this.estaVacia()){
            throw new Exception("La cola esta vacia");

        }

        Pacientes antiguoFrente = frente.getPaciente();
        frente = frente.getSiguiente();
        if (this.estaVacia()){
           fin = null;
        }

        return antiguoFrente;

    }
    /** @return true si la estructura esta vacia */
    public boolean estaVacia(){
        return frente == null;
    }
    /** Imprime las fichas pendientes de la cola en orden FIFO. */
    public void imprimirCola() {
        if (this.estaVacia()) {
            System.out.println("La cola esta vacia.");
            return;
        }
        Nodo actual = frente;
        while (actual != null) {
            System.out.println(actual.getPaciente().getNumeroFicha() + " - "
                    + actual.getPaciente().getNombre() + " - "
                    + actual.getPaciente().getCedula());
            actual = actual.getSiguiente();
        }
        System.out.println();
    }

    /**
     * Elimina una ficha de cualquier posicion de la cola sin alterar el orden
     * de los demas pacientes. Actualiza frente y fin cuando corresponde.
     *
     * @param numeroFicha identificador de la ficha a retirar
     * @return paciente retirado, o null si la ficha no existe o es invalida
     */
    public Pacientes eliminarPorFicha(String numeroFicha) {
        if (numeroFicha == null || numeroFicha.trim().isEmpty()) {
            return null;
        }
        String fichaBuscada = numeroFicha.trim();
        Nodo actual = frente;
        Nodo anterior = null;
        while (actual != null) {
            if (actual.getPaciente().getNumeroFicha().equalsIgnoreCase(fichaBuscada)) {
                if (anterior == null) {
                    frente = actual.getSiguiente();
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                }
                if (actual == fin) {
                    fin = anterior;
                }
                // Si se elimino el unico nodo, ambas referencias quedan nulas.
                if (frente == null) {
                    fin = null;
                }
                actual.setSiguiente(null);
                return actual.getPaciente();
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }
        return null;
    }
    /** Asigna frente. */
    public void setFrente(Nodo frente) { this.frente = frente; }
    /** Asigna fin. */
    public void setFin(Nodo fin) { this.fin = fin; }
}
