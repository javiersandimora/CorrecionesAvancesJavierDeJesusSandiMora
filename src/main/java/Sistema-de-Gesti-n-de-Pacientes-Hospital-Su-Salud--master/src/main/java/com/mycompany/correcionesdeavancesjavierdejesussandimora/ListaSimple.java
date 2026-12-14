package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Lista enlazada simple basada en la estructura vista en clase.
 * Su insercion ordenada se adapta a los registros de la bitacora,
 * manteniendo el criterio de cedula de menor a mayor.
 */
public class ListaSimple {
    private NodoBitacora cabeza;

    /** Constructor de ListaSimple. */
    public ListaSimple() {
        cabeza = null;
    }

    /** @return cabeza */
    public NodoBitacora getCabeza() {
        return cabeza;
    }

    /** Asigna cabeza. */
    public void setCabeza(NodoBitacora cabeza) {
        this.cabeza = cabeza;
    }

    /**
     * Inserta un registro en orden ascendente por cedula.
     * Sigue los casos de insercion de ListaSimple del curso:
     * lista vacia, nuevo primero e insercion en medio/final.
     */
    public void insertarOrdenado(RegistroBitacora registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo.");
        }
        NodoBitacora nuevoNodo = new NodoBitacora(registro);

        if (this.getCabeza() == null) {
            cabeza = nuevoNodo;
        } else if (registro.getCedula().compareTo(cabeza.getRegistro().getCedula()) < 0) {
            nuevoNodo.setSiguiente(cabeza);
            cabeza = nuevoNodo;
        } else {
            NodoBitacora auxiliar = cabeza;
            while (auxiliar.getSiguiente() != null
                    && auxiliar.getSiguiente().getRegistro().getCedula()
                            .compareTo(registro.getCedula()) <= 0) {
                auxiliar = auxiliar.getSiguiente();
            }
            nuevoNodo.setSiguiente(auxiliar.getSiguiente());
            auxiliar.setSiguiente(nuevoNodo);
        }
    }
}
