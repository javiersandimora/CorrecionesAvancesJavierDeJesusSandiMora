package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Nodo de la pila vista en clase (dato, abajo), adaptado para guardar una queja.
 */
public class NodoQueja {
    private Queja dato;
    private NodoQueja abajo;

    /** Crea un nodo vacio. */
    public NodoQueja() {
    }

    /**
     * Crea un nodo con la queja indicada.
     * @param dato queja del nodo
     */
    public NodoQueja(Queja dato) {
        this.dato = dato;
    }

    /** @return queja almacenada */
    public Queja getDato() { return dato; }
    /** @param dato nueva queja */
    public void setDato(Queja dato) { this.dato = dato; }
    /** @return nodo que esta debajo */
    public NodoQueja getAbajo() { return abajo; }
    /** @param abajo nodo que queda debajo */
    public void setAbajo(NodoQueja abajo) { this.abajo = abajo; }
}
