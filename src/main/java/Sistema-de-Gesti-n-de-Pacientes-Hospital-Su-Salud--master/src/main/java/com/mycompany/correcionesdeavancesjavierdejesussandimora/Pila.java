package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Pila dinamica basada en PilaDinamica vista en clase (cima, apilar,
 * desapilar, retornaCima, esVacia, imprimirPila), adaptada para quejas.
 */
public class Pila {
    private NodoQueja cima;

    /** Inicializa la pila vacia. */
    public Pila() {
        this.cima = null;
    }

    /**
     * Inserta un elemento en la cima (push).
     * @param queja queja a apilar
     */
    public void apilar(Queja queja) {
        if (queja == null) {
            throw new IllegalArgumentException("La queja no puede ser null.");
        }
        NodoQueja miNodo = new NodoQueja(queja);
        if (this.cima == null) {
            // Caso 1: la pila esta vacia.
            cima = miNodo;
        } else {
            // Caso 2: la pila tiene elementos.
            miNodo.setAbajo(cima);
            cima = miNodo;
        }
    }

    /**
     * Saca el elemento de la cima (pop).
     * @return nodo retirado o null si la pila esta vacia
     */
    public NodoQueja desapilar() {
        if (this.cima == null) {
            System.out.println("Error, la pila está vacía, no se puede desapilar");
            return null;
        }
        NodoQueja nodoTemporal = cima;
        cima = cima.getAbajo();
        return nodoTemporal;
    }

    /** @return nodo de la cima sin eliminarlo (peek) */
    public NodoQueja retornaCima() {
        return cima;
    }

    /** @return true si la pila esta vacia */
    public boolean esVacia() {
        return cima == null;
    }

    /** Recorre la pila e imprime sus elementos sin alterarla. */
    public void imprimirPila() {
        if (esVacia()) {
            System.out.println("No hay quejas registradas.");
        } else {
            NodoQueja actual = cima;
            while (actual != null) {
                System.out.println(actual.getDato());
                actual = actual.getAbajo();
            }
        }
    }

    /** @return cantidad de elementos de la pila */
    public int retornaTamano() {
        int contador = 0;
        NodoQueja actual = cima;
        while (actual != null) {
            contador++;
            actual = actual.getAbajo();
        }
        return contador;
    }
}
