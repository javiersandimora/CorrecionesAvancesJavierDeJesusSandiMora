package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/**
 * Lista circular basada en ListaCircular vista en clase.
 * Se adapta a los dos historiales del expediente: citas y medicamentos.
 * Cada tipo conserva su propia cabeza y ultimo, sin utilizar Lista<T>.
 */
public class ListaCircular {
    private NodoCita primeroCita;
    private NodoCita ultimoCita;
    private NodoMedicamento primeroMedicamento;
    private NodoMedicamento ultimoMedicamento;

    /** Constructor de ListaCircular. */
    public ListaCircular() {
        primeroCita = null;
        ultimoCita = null;
        primeroMedicamento = null;
        ultimoMedicamento = null;
    }

    /** @return primero cita */
    public NodoCita getPrimeroCita() { return primeroCita; }
    /** @return ultimo cita */
    public NodoCita getUltimoCita() { return ultimoCita; }
    /** @return primero medicamento */
    public NodoMedicamento getPrimeroMedicamento() { return primeroMedicamento; }
    /** @return ultimo medicamento */
    public NodoMedicamento getUltimoMedicamento() { return ultimoMedicamento; }

    /** Asigna primero cita. */
    public void setPrimeroCita(NodoCita nodo) { primeroCita = nodo; }
    /** Asigna ultimo cita. */
    public void setUltimoCita(NodoCita nodo) { ultimoCita = nodo; }
    /** Asigna primero medicamento. */
    public void setPrimeroMedicamento(NodoMedicamento nodo) { primeroMedicamento = nodo; }
    /** Asigna ultimo medicamento. */
    public void setUltimoMedicamento(NodoMedicamento nodo) { ultimoMedicamento = nodo; }

    /** Inserta una cita ordenada cronologicamente, siguiendo los casos de ListaCircular. */
    public void insertarOrdenado(Cita cita) {
        if (cita == null || cita.getFecha() == null) {
            throw new IllegalArgumentException("La cita y su fecha son obligatorias.");
        }
        NodoCita nuevoNodo = new NodoCita(cita);
        if (primeroCita == null) {
            primeroCita = nuevoNodo;
            ultimoCita = nuevoNodo;
            ultimoCita.setSiguiente(primeroCita);
        } else if (!cita.getFecha().after(primeroCita.getCita().getFecha())) {
            ultimoCita.setSiguiente(nuevoNodo);
            nuevoNodo.setSiguiente(primeroCita);
            primeroCita = nuevoNodo;
        } else if (!cita.getFecha().before(ultimoCita.getCita().getFecha())) {
            ultimoCita.setSiguiente(nuevoNodo);
            ultimoCita = nuevoNodo;
            ultimoCita.setSiguiente(primeroCita);
        } else {
            NodoCita auxiliar = primeroCita;
            while (auxiliar.getSiguiente() != primeroCita
                    && !auxiliar.getSiguiente().getCita().getFecha().after(cita.getFecha())) {
                auxiliar = auxiliar.getSiguiente();
            }
            nuevoNodo.setSiguiente(auxiliar.getSiguiente());
            auxiliar.setSiguiente(nuevoNodo);
        }
    }

    /** Inserta un medicamento ordenado cronologicamente, siguiendo los casos de ListaCircular. */
    public void insertarOrdenado(Medicamento medicamento) {
        if (medicamento == null || medicamento.getFechaPrescripcion() == null) {
            throw new IllegalArgumentException("El medicamento y su fecha son obligatorios.");
        }
        NodoMedicamento nuevoNodo = new NodoMedicamento(medicamento);
        if (primeroMedicamento == null) {
            primeroMedicamento = nuevoNodo;
            ultimoMedicamento = nuevoNodo;
            ultimoMedicamento.setSiguiente(primeroMedicamento);
        } else if (!medicamento.getFechaPrescripcion().after(
                primeroMedicamento.getMedicamento().getFechaPrescripcion())) {
            ultimoMedicamento.setSiguiente(nuevoNodo);
            nuevoNodo.setSiguiente(primeroMedicamento);
            primeroMedicamento = nuevoNodo;
        } else if (!medicamento.getFechaPrescripcion().before(
                ultimoMedicamento.getMedicamento().getFechaPrescripcion())) {
            ultimoMedicamento.setSiguiente(nuevoNodo);
            ultimoMedicamento = nuevoNodo;
            ultimoMedicamento.setSiguiente(primeroMedicamento);
        } else {
            NodoMedicamento auxiliar = primeroMedicamento;
            while (auxiliar.getSiguiente() != primeroMedicamento
                    && !auxiliar.getSiguiente().getMedicamento().getFechaPrescripcion()
                            .after(medicamento.getFechaPrescripcion())) {
                auxiliar = auxiliar.getSiguiente();
            }
            nuevoNodo.setSiguiente(auxiliar.getSiguiente());
            auxiliar.setSiguiente(nuevoNodo);
        }
    }
}
