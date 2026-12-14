package com.mycompany.correcionesdeavancesjavierdejesussandimora;

/** Representa el expediente médico y sus dos historiales circulares. */
public class Expediente {
    private String cedula;
    private String nombre;
    private int edad;
    private String genero;
    private ListaCitas historicoCitas;
    private ListaMedicamentos historicoMedicamentos;

    /** Crea el expediente e inicializa las listas de citas y medicamentos. */
    public Expediente(String cedula, String nombre, int edad, String genero) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.historicoCitas = new ListaCitas();
        this.historicoMedicamentos = new ListaMedicamentos();
    }
    /** @return cedula */
    public String getCedula() { return cedula; }
    /** Asigna cedula. */
    public void setCedula(String cedula) { this.cedula = cedula; }
    /** @return nombre */
    public String getNombre() { return nombre; }
    /** Asigna nombre. */
    public void setNombre(String nombre) { this.nombre = nombre; }
    /** @return edad */
    public int getEdad() { return edad; }
    /** Asigna edad. */
    public void setEdad(int edad) { this.edad = edad; }
    /** @return genero */
    public String getGenero() { return genero; }
    /** Asigna genero. */
    public void setGenero(String genero) { this.genero = genero; }
    /** @return historico citas */
    public ListaCitas getHistoricoCitas() { return historicoCitas; }
    /** Asigna historico citas. */
    public void setHistoricoCitas(ListaCitas historicoCitas) { this.historicoCitas = historicoCitas; }
    /** @return historico medicamentos */
    public ListaMedicamentos getHistoricoMedicamentos() { return historicoMedicamentos; }
    /** Asigna historico medicamentos. */
    public void setHistoricoMedicamentos(ListaMedicamentos historicoMedicamentos) { this.historicoMedicamentos = historicoMedicamentos; }

    /** Muestra los datos personales básicos del paciente. */
    public void mostrarDatosPersonales() {
        System.out.println("Cédula: " + cedula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Género: " + genero);
    }
}
