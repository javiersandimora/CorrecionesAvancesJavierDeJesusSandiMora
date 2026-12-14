package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Pila de quejas. Hereda de Pila (PilaDinamica vista en clase) y reutiliza
 * apilar e imprimirPila; agrega una consulta de la queja mas reciente.
 */
public class PilaQuejas extends Pila {

    /** Crea una pila de quejas vacia. */
    public PilaQuejas() {
        super();
    }

    /** @return la queja mas reciente o null si no hay quejas */
    public Queja ultimaQueja() {
        NodoQueja cima = retornaCima();
        return cima == null ? null : cima.getDato();
    }
}
