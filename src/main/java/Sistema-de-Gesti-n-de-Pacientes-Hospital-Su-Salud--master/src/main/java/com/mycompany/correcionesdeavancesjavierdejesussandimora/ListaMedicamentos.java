package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Historial circular de medicamentos que reutiliza la insercion de ListaCircular. */
public class ListaMedicamentos extends ListaCircular {

    /** Constructor de ListaMedicamentos. */
    public ListaMedicamentos() {
        super();
    }

    /** @return cabeza */
    public NodoMedicamento getCabeza() { return getPrimeroMedicamento(); }
    /** Asigna cabeza. */
    public void setCabeza(NodoMedicamento cabeza) { setPrimeroMedicamento(cabeza); }
    /** @return ultimo */
    public NodoMedicamento getUltimo() { return getUltimoMedicamento(); }
    /** Asigna ultimo. */
    public void setUltimo(NodoMedicamento ultimo) { setUltimoMedicamento(ultimo); }

    /** @return true si la estructura esta vacia */
    public boolean estaVacia() { return getPrimeroMedicamento() == null; }

    /** Delega la insercion cronologica a ListaCircular. */
    public void insertar(Medicamento medicamento) {
        super.insertarOrdenado(medicamento);
    }

    /** Imprime todos los medicamentos registrados. */
    public void imprimir() {
        if (estaVacia()) {
            System.out.println("   Sin medicamentos registrados.");
            return;
        }
        NodoMedicamento aux = getCabeza();
        int i = 1;
        do {
            System.out.println("   " + i + ". " + aux.getMedicamento());
            i++;
            aux = aux.getSiguiente();
        } while (aux != getCabeza());
    }
}
