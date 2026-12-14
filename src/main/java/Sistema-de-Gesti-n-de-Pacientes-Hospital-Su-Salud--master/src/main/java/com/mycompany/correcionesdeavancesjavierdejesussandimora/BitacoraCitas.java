package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Bitacora diaria que hereda la lista simple del curso. */
public class BitacoraCitas extends ListaSimple {

    /** Constructor de BitacoraCitas. */
    public BitacoraCitas() {
        super();
    }

    /** @return true si la estructura esta vacia */
    public boolean estaVacia() {
        return getCabeza() == null;
    }

    /** Delega la insercion ordenada a la clase padre ListaSimple. */
    public void insertar(RegistroBitacora registro) {
        super.insertarOrdenado(registro);
    }

    /** Imprime la bitacora con colores segun el tiempo de espera. */
    public void imprimir() {
        if (estaVacia()) {
            System.out.println("No hay citas registradas en el dia.");
            return;
        }
        String reset = "\u001B[0m";
        NodoBitacora aux = getCabeza();
        while (aux != null) {
            System.out.println(aux.getRegistro().getColor() + aux.getRegistro() + reset);
            aux = aux.getSiguiente();
        }
        System.out.println();
        System.out.println("Verde: 1 a 30 s | Amarillo: mas de 30 s y menos de 1 min | Rojo: mas de 1 min");
    }
}
