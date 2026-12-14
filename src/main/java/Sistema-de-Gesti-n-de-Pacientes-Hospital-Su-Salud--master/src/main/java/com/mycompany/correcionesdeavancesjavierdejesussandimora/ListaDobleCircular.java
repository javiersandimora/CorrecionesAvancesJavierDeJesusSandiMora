package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Lista doble circular basada en la estructura y los casos de insercion
 * ordenada de ListaDobleCircular vista en clase, adaptada a Expediente.
 */
public class ListaDobleCircular {
    private NodoExpediente primero;
    private NodoExpediente ultimo;

    /** Constructor de ListaDobleCircular. */
    public ListaDobleCircular() {
        primero = null;
        ultimo = null;
    }

    /** @return primero */
    public NodoExpediente getPrimero() {
        return primero;
    }

    /** @return ultimo */
    public NodoExpediente getUltimo() {
        return ultimo;
    }

    /** Asigna primero. */
    public void setPrimero(NodoExpediente primero) {
        this.primero = primero;
    }

    /** Asigna ultimo. */
    public void setUltimo(NodoExpediente ultimo) {
        this.ultimo = ultimo;
    }

    /**
     * Inserta expedientes ordenados por cedula, conservando los enlaces
     * siguiente/anterior y la circularidad de la lista.
     */
    public void insertarOrdenado(Expediente expediente) {
        if (expediente == null) {
            throw new IllegalArgumentException("El expediente no puede ser nulo.");
        }

        NodoExpediente nuevoNodo = new NodoExpediente(expediente);

        if (this.getPrimero() == null) {
            primero = nuevoNodo;
            ultimo = primero;
            ultimo.setSiguiente(primero);
            primero.setAnterior(ultimo);
        } else if (expediente.getCedula().compareTo(primero.getExpediente().getCedula()) < 0) {
            nuevoNodo.setSiguiente(primero);
            primero.setAnterior(nuevoNodo);
            primero = nuevoNodo;
            primero.setAnterior(ultimo);
            ultimo.setSiguiente(primero);
        } else if (expediente.getCedula().compareTo(ultimo.getExpediente().getCedula()) >= 0) {
            ultimo.setSiguiente(nuevoNodo);
            nuevoNodo.setAnterior(ultimo);
            ultimo = nuevoNodo;
            ultimo.setSiguiente(primero);
            primero.setAnterior(ultimo);
        } else {
            NodoExpediente auxiliar = primero;
            while (auxiliar.getSiguiente() != primero
                    && auxiliar.getSiguiente().getExpediente().getCedula()
                            .compareTo(expediente.getCedula()) < 0) {
                auxiliar = auxiliar.getSiguiente();
            }
            nuevoNodo.setSiguiente(auxiliar.getSiguiente());
            nuevoNodo.setAnterior(auxiliar);
            auxiliar.setSiguiente(nuevoNodo);
            nuevoNodo.getSiguiente().setAnterior(nuevoNodo);
        }
    }
}
