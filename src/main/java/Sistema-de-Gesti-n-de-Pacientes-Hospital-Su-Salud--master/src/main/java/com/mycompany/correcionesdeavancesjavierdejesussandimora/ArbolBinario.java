package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Arbol Binario de Busqueda basado en la clase ArbolBinario vista en clase
 * (metodo envoltura publico + metodo recursivo privado, casos menor/mayor).
 * Se adapta para almacenar expedientes ordenados por cedula.
 */
public class ArbolBinario {
    private NodoArbol raiz;

    /** Crea un arbol vacio. */
    public ArbolBinario() {
        this.raiz = null;
    }

    /**
     * Crea un arbol con la raiz indicada.
     * @param raiz nodo raiz
     */
    public ArbolBinario(NodoArbol raiz) {
        this.raiz = raiz;
    }

    /** @return nodo raiz del arbol */
    public NodoArbol getRaiz() {
        return raiz;
    }

    /** @param raiz nueva raiz del arbol */
    public void setRaiz(NodoArbol raiz) {
        this.raiz = raiz;
    }

    /**
     * Metodo envoltura (wrapper) publico que llama al metodo recursivo.
     * @param expediente expediente a insertar
     */
    public void insertar(Expediente expediente) {
        raiz = this.insertar(raiz, expediente);
    }

    /** Metodo recursivo con la logica de insercion vista en clase. */
    private NodoArbol insertar(NodoArbol nodoActual, Expediente expediente) {
        // Caso 1: el nodo actual esta vacio.
        if (nodoActual == null) {
            return new NodoArbol(expediente);
        }
        int comparacion = expediente.getCedula().compareTo(nodoActual.getExpediente().getCedula());
        if (comparacion < 0) {
            // Caso 2: el valor a insertar es menor, se va por la izquierda.
            NodoArbol aux = insertar(nodoActual.getNodoIzq(), expediente);
            nodoActual.setNodoIzq(aux);
        } else if (comparacion > 0) {
            // Caso 3: el valor a insertar es mayor, se va por la derecha.
            NodoArbol aux = insertar(nodoActual.getNodoDer(), expediente);
            nodoActual.setNodoDer(aux);
        } else {
            // Adaptacion: cedula repetida, se actualiza el expediente existente.
            nodoActual.setExpediente(expediente);
        }
        return nodoActual;
    }

    /** Metodo envoltura del recorrido inorden. */
    public void inOrden() {
        inOrden(raiz);
        System.out.println();
    }

    private void inOrden(NodoArbol nodoActual) {
        if (nodoActual != null) {
            inOrden(nodoActual.getNodoIzq());
            System.out.print(nodoActual.getExpediente().getCedula() + " ");
            inOrden(nodoActual.getNodoDer());
        }
    }

    /** Metodo envoltura del recorrido preorden. */
    public void preOrden() {
        preOrden(raiz);
        System.out.println();
    }

    private void preOrden(NodoArbol nodoActual) {
        if (nodoActual != null) {
            System.out.print(nodoActual.getExpediente().getCedula() + " ");
            preOrden(nodoActual.getNodoIzq());
            preOrden(nodoActual.getNodoDer());
        }
    }

    /** Metodo envoltura del recorrido postorden. */
    public void postOrden() {
        postOrden(raiz);
        System.out.println();
    }

    private void postOrden(NodoArbol nodoActual) {
        if (nodoActual != null) {
            postOrden(nodoActual.getNodoIzq());
            postOrden(nodoActual.getNodoDer());
            System.out.print(nodoActual.getExpediente().getCedula() + " ");
        }
    }
}
