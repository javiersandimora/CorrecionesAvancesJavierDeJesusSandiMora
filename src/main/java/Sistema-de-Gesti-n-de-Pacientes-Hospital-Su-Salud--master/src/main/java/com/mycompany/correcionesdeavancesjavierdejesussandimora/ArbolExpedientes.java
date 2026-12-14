package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Expediente unico de pacientes en un ABB ordenado por cedula.
 * Hereda de ArbolBinario (clase vista en clase) y reutiliza su insercion;
 * solo agrega busqueda, conteo e impresion completa de expedientes.
 */
public class ArbolExpedientes extends ArbolBinario {
    private int cantidad;

    /** Crea un ABB de expedientes vacio. */
    public ArbolExpedientes() {
        super();
        cantidad = 0;
    }

    /** @return cantidad de expedientes distintos en el arbol */
    public int getCantidad() { return cantidad; }

    /** @param cantidad cantidad de expedientes */
    public void setCantidad(int cantidad) { this.cantidad = Math.max(0, cantidad); }

    /** @return true si el arbol esta vacio */
    public boolean estaVacio() { return getRaiz() == null; }

    /**
     * Inserta un expediente delegando en la insercion de ArbolBinario.
     * Si la cedula ya existe, la clase padre actualiza el expediente.
     * @param expediente expediente a insertar
     */
    @Override
    public void insertar(Expediente expediente) {
        if (expediente == null || expediente.getCedula() == null) {
            throw new IllegalArgumentException("El expediente y su cédula son obligatorios.");
        }
        boolean esNuevo = buscar(expediente.getCedula()) == null;
        super.insertar(expediente);
        if (esNuevo) {
            cantidad++;
        }
    }

    /**
     * Busca un expediente por cedula recorriendo el ABB.
     * @param cedula cedula a buscar
     * @return expediente encontrado o null
     */
    public Expediente buscar(String cedula) {
        if (cedula == null) return null;
        NodoArbol actual = getRaiz();
        while (actual != null) {
            int comparacion = cedula.compareTo(actual.getExpediente().getCedula());
            if (comparacion == 0) return actual.getExpediente();
            actual = comparacion < 0 ? actual.getNodoIzq() : actual.getNodoDer();
        }
        return null;
    }

    /** Recorre el ABB en inorden y muestra cada expediente completo. */
    public void imprimirEnOrden() { imprimirEnOrden(getRaiz()); }

    private void imprimirEnOrden(NodoArbol actual) {
        if (actual == null) return;
        imprimirEnOrden(actual.getNodoIzq());
        Expediente expediente = actual.getExpediente();
        expediente.mostrarDatosPersonales();
        System.out.println("Histórico de citas:");
        expediente.getHistoricoCitas().imprimir();
        System.out.println("Histórico de medicamentos:");
        expediente.getHistoricoMedicamentos().imprimir();
        System.out.println("-----------------------------------");
        imprimirEnOrden(actual.getNodoDer());
    }
}
