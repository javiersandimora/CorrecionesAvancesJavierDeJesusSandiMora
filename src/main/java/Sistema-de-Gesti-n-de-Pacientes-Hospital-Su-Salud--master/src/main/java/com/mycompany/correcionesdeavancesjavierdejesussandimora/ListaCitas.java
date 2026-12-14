package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Historial circular de citas que reutiliza la insercion de ListaCircular. */
public class ListaCitas extends ListaCircular {

    /** Constructor de ListaCitas. */
    public ListaCitas() {
        super();
    }

    /** @return cabeza */
    public NodoCita getCabeza() { return getPrimeroCita(); }
    /** Asigna cabeza. */
    public void setCabeza(NodoCita cabeza) { setPrimeroCita(cabeza); }
    /** @return ultimo */
    public NodoCita getUltimo() { return getUltimoCita(); }
    /** Asigna ultimo. */
    public void setUltimo(NodoCita ultimo) { setUltimoCita(ultimo); }

    /** @return true si la estructura esta vacia */
    public boolean estaVacia() { return getPrimeroCita() == null; }

    /** Delega la insercion cronologica a ListaCircular. */
    public void insertar(Cita cita) {
        super.insertarOrdenado(cita);
    }

    /** Imprime todas las citas registradas. */
    public void imprimir() {
        if (estaVacia()) {
            System.out.println("   Sin citas registradas.");
            return;
        }
        NodoCita aux = getCabeza();
        int i = 1;
        do {
            System.out.println("   " + i + ". " + aux.getCita());
            i++;
            aux = aux.getSiguiente();
        } while (aux != getCabeza());
    }
}
