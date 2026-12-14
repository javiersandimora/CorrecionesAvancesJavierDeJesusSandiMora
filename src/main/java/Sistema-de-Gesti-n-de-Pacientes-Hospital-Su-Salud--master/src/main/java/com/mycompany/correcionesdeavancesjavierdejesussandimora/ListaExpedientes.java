package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Lista de expedientes que hereda la lista doble circular del curso. */
public class ListaExpedientes extends ListaDobleCircular {

    /** Constructor de ListaExpedientes. */
    public ListaExpedientes() {
        super();
    }

    /** @return true si la estructura esta vacia */
    public boolean estaVacia() {
        return getPrimero() == null;
    }

    /** @return cabeza */
    public NodoExpediente getCabeza() {
        return getPrimero();
    }

    /** Asigna cabeza. */
    public void setCabeza(NodoExpediente cabeza) {
        setPrimero(cabeza);
    }

    /** Busca un expediente por cedula recorriendo la lista circular. */
    public Expediente buscar(String cedula) {
        if (estaVacia()) {
            return null;
        }
        NodoExpediente aux = getPrimero();
        do {
            if (aux.getExpediente().getCedula().equals(cedula)) {
                return aux.getExpediente();
            }
            aux = aux.getSiguiente();
        } while (aux != getPrimero());
        return null;
    }

    /** Delega la insercion ordenada a la clase padre ListaDobleCircular. */
    public void insertar(Expediente expediente) {
        Expediente existente = buscar(expediente.getCedula());
        if (existente != null) {
            existente.setNombre(expediente.getNombre());
            existente.setEdad(expediente.getEdad());
            existente.setGenero(expediente.getGenero());
            return;
        }
        super.insertarOrdenado(expediente);
    }
}
