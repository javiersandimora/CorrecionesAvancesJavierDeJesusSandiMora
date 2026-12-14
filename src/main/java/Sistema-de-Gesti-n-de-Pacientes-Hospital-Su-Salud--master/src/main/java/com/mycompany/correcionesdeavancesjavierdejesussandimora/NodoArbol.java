package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Nodo del arbol binario visto en clase (dato, nodoIzq, nodoDer),
 * adaptado para guardar un expediente.
 */
public class NodoArbol {
    private Expediente expediente;
    private NodoArbol nodoIzq;
    private NodoArbol nodoDer;

    /** Crea un nodo vacio. */
    public NodoArbol() {
    }

    /**
     * Crea un nodo con el expediente indicado.
     * @param expediente dato del nodo
     */
    public NodoArbol(Expediente expediente) {
        this.expediente = expediente;
        this.nodoIzq = this.nodoDer = null;
    }

    /** @return expediente del nodo */
    public Expediente getExpediente() { return expediente; }
    /** @param expediente nuevo expediente */
    public void setExpediente(Expediente expediente) { this.expediente = expediente; }
    /** @return hijo izquierdo */
    public NodoArbol getNodoIzq() { return nodoIzq; }
    /** @param nodoIzq nuevo hijo izquierdo */
    public void setNodoIzq(NodoArbol nodoIzq) { this.nodoIzq = nodoIzq; }
    /** @return hijo derecho */
    public NodoArbol getNodoDer() { return nodoDer; }
    /** @param nodoDer nuevo hijo derecho */
    public void setNodoDer(NodoArbol nodoDer) { this.nodoDer = nodoDer; }

    /** @return hijo izquierdo (alias usado por el modulo BI) */
    public NodoArbol getIzquierdo() { return nodoIzq; }
    /** @return hijo derecho (alias usado por el modulo BI) */
    public NodoArbol getDerecho() { return nodoDer; }
}
