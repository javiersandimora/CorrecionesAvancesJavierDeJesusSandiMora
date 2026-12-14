package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Módulo de Inteligencia de Negocios basado en recorridos del ABB. */
public class ModuloBI {
    private ArbolExpedientes arbol;

    /** Constructor de ModuloBI. */
    public ModuloBI(ArbolExpedientes arbol) { this.arbol = arbol; }
    /** @return arbol */
    public ArbolExpedientes getArbol() { return arbol; }
    /** Asigna arbol. */
    public void setArbol(ArbolExpedientes arbol) { this.arbol = arbol; }

    /** Cuenta y presenta la frecuencia de cada diagnóstico almacenado en las citas. */
    public void analizarEnfermedades() {
        ListaFrecuencias frecuencias = new ListaFrecuencias();
        acumularDiagnosticos(arbol.getRaiz(), frecuencias);
        System.out.println("\nANÁLISIS DE ENFERMEDADES MÁS FRECUENTES");
        frecuencias.imprimir();
    }

    private void acumularDiagnosticos(NodoArbol nodo, ListaFrecuencias frecuencias) {
        if (nodo == null) return;
        acumularDiagnosticos(nodo.getIzquierdo(), frecuencias);
        NodoCita cita = nodo.getExpediente().getHistoricoCitas().getCabeza();
        if (cita != null) {
            NodoCita actual = cita;
            do {
                frecuencias.registrar(actual.getCita().getDiagnostico());
                actual = actual.getSiguiente();
            } while (actual != cita);
        }
        acumularDiagnosticos(nodo.getDerecho(), frecuencias);
    }

    /** Totaliza pacientes menores, adultos y adultos mayores. */
    public void segmentarPacientes() {
        ContadorEdades totales = new ContadorEdades();
        contarEdades(arbol.getRaiz(), totales);
        System.out.println("\nSEGMENTACIÓN DE PACIENTES");
        System.out.println("Menores de edad: " + totales.menores);
        System.out.println("Adultos: " + totales.adultos);
        System.out.println("Adultos mayores: " + totales.mayores);
    }

    private void contarEdades(NodoArbol nodo, ContadorEdades totales) {
        if (nodo == null) return;
        contarEdades(nodo.getIzquierdo(), totales);
        int edad = nodo.getExpediente().getEdad();
        if (edad < 18) totales.menores++;
        else if (edad < 65) totales.adultos++;
        else totales.mayores++;
        contarEdades(nodo.getDerecho(), totales);
    }

    /**
     * Busca pacientes que cumplan los filtros informados. Los parámetros nulos
     * o vacíos se ignoran; se requiere al menos un criterio.
     */
    public int buscarPatrones(Integer edadInicial, Integer edadFinal, String diagnostico,
            String genero, String medicamento) {
        if ((edadInicial == null) != (edadFinal == null)) {
            throw new IllegalArgumentException("El rango de edad requiere edad inicial y edad final.");
        }
        if (edadInicial == null && vacio(diagnostico)
                && vacio(genero) && vacio(medicamento)) {
            throw new IllegalArgumentException("Debe indicar al menos un parámetro de búsqueda.");
        }
        return contarCoincidencias(arbol.getRaiz(), edadInicial, edadFinal,
                diagnostico, genero, medicamento);
    }

    private int contarCoincidencias(NodoArbol nodo, Integer edadInicial, Integer edadFinal,
            String diagnostico, String genero, String medicamento) {
        if (nodo == null) return 0;
        int total = contarCoincidencias(nodo.getIzquierdo(), edadInicial, edadFinal,
                diagnostico, genero, medicamento);
        if (cumple(nodo.getExpediente(), edadInicial, edadFinal, diagnostico, genero, medicamento)) total++;
        total += contarCoincidencias(nodo.getDerecho(), edadInicial, edadFinal,
                diagnostico, genero, medicamento);
        return total;
    }

    private boolean cumple(Expediente e, Integer edadInicial, Integer edadFinal,
            String diagnostico, String genero, String medicamento) {
        if (edadInicial != null && e.getEdad() < edadInicial) return false;
        if (edadFinal != null && e.getEdad() > edadFinal) return false;
        if (!vacio(genero) && !e.getGenero().equalsIgnoreCase(genero.trim())) return false;
        if (!vacio(diagnostico) && !contieneDiagnostico(e, diagnostico)) return false;
        if (!vacio(medicamento) && !contieneMedicamento(e, medicamento)) return false;
        return true;
    }

    private boolean contieneDiagnostico(Expediente e, String filtro) {
        NodoCita cabeza = e.getHistoricoCitas().getCabeza();
        if (cabeza == null) return false;
        NodoCita actual = cabeza;
        do {
            if (actual.getCita().getDiagnostico().toLowerCase().contains(filtro.trim().toLowerCase())) return true;
            actual = actual.getSiguiente();
        } while (actual != cabeza);
        return false;
    }

    private boolean contieneMedicamento(Expediente e, String filtro) {
        NodoMedicamento cabeza = e.getHistoricoMedicamentos().getCabeza();
        if (cabeza == null) return false;
        NodoMedicamento actual = cabeza;
        do {
            if (actual.getMedicamento().getNombre().toLowerCase().contains(filtro.trim().toLowerCase())) return true;
            actual = actual.getSiguiente();
        } while (actual != cabeza);
        return false;
    }

    private boolean vacio(String texto) { return texto == null || texto.trim().isEmpty(); }

    private static class ContadorEdades {
        private int menores;
        private int adultos;
        private int mayores;
        /** @return menores */
        public int getMenores() { return menores; }
        /** Asigna menores. */
        public void setMenores(int menores) { this.menores = menores; }
        /** @return adultos */
        public int getAdultos() { return adultos; }
        /** Asigna adultos. */
        public void setAdultos(int adultos) { this.adultos = adultos; }
        /** @return mayores */
        public int getMayores() { return mayores; }
        /** Asigna mayores. */
        public void setMayores(int mayores) { this.mayores = mayores; }
    }

    /** Consulta de valor agregado: identifica pacientes con dos o más citas registradas. */
    public void propuestaValor() {
        int total = contarPacientesConVariasCitas(arbol.getRaiz());
        System.out.println("\nPROPUESTA DE VALOR: SEGUIMIENTO DE PACIENTES RECURRENTES");
        System.out.println("Pacientes con dos o más citas registradas: " + total);
        System.out.println("Uso sugerido: priorizar seguimiento preventivo y continuidad de atención.");
    }

    private int contarPacientesConVariasCitas(NodoArbol nodo) {
        if (nodo == null) return 0;
        int total = contarPacientesConVariasCitas(nodo.getIzquierdo())
                + contarPacientesConVariasCitas(nodo.getDerecho());
        int citas = 0;
        NodoCita cabeza = nodo.getExpediente().getHistoricoCitas().getCabeza();
        if (cabeza != null) {
            NodoCita actual = cabeza;
            do {
                citas++;
                actual = actual.getSiguiente();
            } while (actual != cabeza);
        }
        if (citas >= 2) total++;
        return total;
    }
}
