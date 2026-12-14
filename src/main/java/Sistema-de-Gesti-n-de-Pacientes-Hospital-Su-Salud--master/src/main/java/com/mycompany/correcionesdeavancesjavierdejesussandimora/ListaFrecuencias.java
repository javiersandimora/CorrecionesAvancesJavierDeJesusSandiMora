package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Lista enlazada simple para acumular frecuencias de diagnósticos. */
public class ListaFrecuencias {
    private NodoFrecuencia cabeza;

    /** Constructor de ListaFrecuencias. */
    public ListaFrecuencias() { cabeza = null; }

    /** Incrementa el diagnóstico si ya existe o lo agrega al final. */
    public void registrar(String diagnostico) {
        if (diagnostico == null || diagnostico.trim().isEmpty()) return;
        String valor = diagnostico.trim();
        NodoFrecuencia actual = cabeza;
        NodoFrecuencia anterior = null;
        while (actual != null) {
            if (actual.getDiagnostico().equalsIgnoreCase(valor)) {
                actual.incrementar();
                return;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }
        NodoFrecuencia nuevo = new NodoFrecuencia(valor);
        if (anterior == null) cabeza = nuevo;
        else anterior.setSiguiente(nuevo);
    }

    /** Imprime los diagnósticos y la cantidad de veces que aparecen. */
    public void imprimir() {
        if (cabeza == null) {
            System.out.println("No hay diagnósticos registrados.");
            return;
        }
        NodoFrecuencia actual = cabeza;
        while (actual != null) {
            System.out.println(actual.getDiagnostico() + ": " + actual.getCantidad() + " casos");
            actual = actual.getSiguiente();
        }
    }
    /** @return cabeza */
    public NodoFrecuencia getCabeza() { return cabeza; }
    /** Asigna cabeza. */
    public void setCabeza(NodoFrecuencia cabeza) { this.cabeza = cabeza; }
}
