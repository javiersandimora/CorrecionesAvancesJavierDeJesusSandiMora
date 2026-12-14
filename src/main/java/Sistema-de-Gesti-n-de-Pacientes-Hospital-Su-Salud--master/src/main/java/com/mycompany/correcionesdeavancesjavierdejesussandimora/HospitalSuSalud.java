package com.mycompany.correcionesdeavancesjavierdejesussandimora;

import com.mycompany.correcionesdeavancesjavierdejesussandimora.GestionQuejas;
import com.mycompany.correcionesdeavancesjavierdejesussandimora.Pacientes;
import com.mycompany.correcionesdeavancesjavierdejesussandimora.GestionPacientes;
import java.util.Scanner;
import java.sql.Timestamp;

/**
 *
 * Emily
 */
public class HospitalSuSalud {

    // Scanner para leer las opciones ingresadas por el usuario
    private static Scanner teclado = new Scanner(System.in);

    private static GestionPacientes gestionPacientes = new GestionPacientes();
    private static GestionQuejas gestionQuejas = new GestionQuejas();
    private static GestionExpedientes gestionExpedientes = new GestionExpedientes();
    private static ArbolExpedientes arbolExpedientes = new ArbolExpedientes();
    private static ModuloBI moduloBI = new ModuloBI(arbolExpedientes);

    /** Constructor de la clase controladora del sistema. */
    public HospitalSuSalud() { }

    /** @return teclado */
    public static Scanner getTeclado() { return teclado; }
    /** Asigna teclado. */
    public static void setTeclado(Scanner teclado) { HospitalSuSalud.teclado = teclado; }
    /** @return gestion pacientes */
    public static GestionPacientes getGestionPacientes() { return gestionPacientes; }
    /** Asigna gestion pacientes. */
    public static void setGestionPacientes(GestionPacientes gestionPacientes) { HospitalSuSalud.gestionPacientes = gestionPacientes; }
    /** @return gestion quejas */
    public static GestionQuejas getGestionQuejas() { return gestionQuejas; }
    /** Asigna gestion quejas. */
    public static void setGestionQuejas(GestionQuejas gestionQuejas) { HospitalSuSalud.gestionQuejas = gestionQuejas; }
    /** @return gestion expedientes */
    public static GestionExpedientes getGestionExpedientes() { return gestionExpedientes; }
    /** Asigna gestion expedientes. */
    public static void setGestionExpedientes(GestionExpedientes gestionExpedientes) { HospitalSuSalud.gestionExpedientes = gestionExpedientes; }
    /** @return arbol expedientes */
    public static ArbolExpedientes getArbolExpedientes() { return arbolExpedientes; }
    /** Asigna arbol expedientes. */
    public static void setArbolExpedientes(ArbolExpedientes arbolExpedientes) {
        HospitalSuSalud.arbolExpedientes = arbolExpedientes;
        HospitalSuSalud.moduloBI = new ModuloBI(arbolExpedientes);
    }
    /** @return modulo b i */
    public static ModuloBI getModuloBI() { return moduloBI; }
    /** Asigna modulo b i. */
    public static void setModuloBI(ModuloBI moduloBI) { HospitalSuSalud.moduloBI = moduloBI; }

    /** Punto de entrada del sistema. */
    public static void main(String[] args) {

        mostrarBienvenida();
        menuPrincipal();

    }

    //Menu Principal
    /** Muestra el menu principal y ejecuta la opcion elegida. */
    public static void menuPrincipal() {

        int opcion = 0;

        do {

            System.out.println("\n-----------------------------------------");
            System.out.println("          HOSPITAL SU SALUD :D ");
            System.out.println("   Sistema de Gestion de Pacientes");
            System.out.println("--------------------------------------------");
            System.out.println();
            System.out.println("MENU PRINCIPAL");
            System.out.println();
            System.out.println("1. Gestionar Llegada de Pacientes");
            System.out.println("2. Consulta de Bitacora de Citas del dia");
            System.out.println("3. Consulta de Expediente unico de Pacientes");
            System.out.println("4. Cargar Expediente desde Archivo (JSON)");
            System.out.println("5. Módulo de Inteligencia Empresarial (BI)");
            System.out.println("6. Ayuda");
            System.out.println("7. Salir");
            System.out.println();
            System.out.print("Seleccione una opcion: ");

            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    menuGestionarLlegada();
                    break;
                case 2:
                    consultarBitacora();
                    break;
                case 3:
                    consultarExpedientes();
                    break;
                case 4:
                    cargarExpedientesArchivo();
                    break;
                case 5:
                    menuBI();
                    break;
                case 6:
                    mostrarAyuda();
                    break;
                case 7:
                    salirSistema();
                    break;
                default:
                    System.out.println();
                    System.out.println("Opcion invalida.");
                    System.out.println("Por favor seleccione una opcion del 1 al 7.");
                    pausar();
                    break;
            }

        } while (opcion != 7);
    }

    /** Solicita la ruta del archivo JSON y carga los expedientes en el ABB. */
    public static void cargarExpedientesArchivo() {
        System.out.println("\n--- CARGAR EXPEDIENTE DESDE ARCHIVO ---");
        System.out.print("Ruta del archivo JSON: ");
        String ruta = teclado.nextLine().trim();
        try {
            int cantidad = new JsonExpedienteLoader().cargar(ruta, arbolExpedientes);
            System.out.println("Expedientes procesados: " + cantidad);
            System.out.println("Total de expedientes en ABB: " + arbolExpedientes.getCantidad());
        } catch (Exception ex) {
            System.out.println("No fue posible cargar el archivo: " + ex.getMessage());
        }
        pausar();
    }

    /** Presenta las cuatro consultas solicitadas para el módulo de BI. */
    public static void menuBI() {
        int opcion;
        do {
            System.out.println("\n--- INTELIGENCIA EMPRESARIAL (BI) ---");
            System.out.println("1. Análisis de enfermedades más frecuentes");
            System.out.println("2. Segmentación de pacientes");
            System.out.println("3. Detección de patrones");
            System.out.println("4. Propuesta de valor");
            System.out.println("5. Regresar");
            System.out.print("Seleccione una opción: ");
            opcion = leerOpcion();
            try {
                if (opcion == 1) moduloBI.analizarEnfermedades();
                else if (opcion == 2) moduloBI.segmentarPacientes();
                else if (opcion == 3) consultarPatrones();
                else if (opcion == 4) moduloBI.propuestaValor();
                else if (opcion != 5) System.out.println("Opción inválida.");
            } catch (Exception ex) {
                System.out.println("No se pudo completar la consulta: " + ex.getMessage());
            }
            if (opcion != 5) pausar();
        } while (opcion != 5);
    }

    /** Recibe de uno a cuatro criterios y muestra cuántos expedientes coinciden. */
    public static void consultarPatrones() {
        System.out.println("\nDeje en blanco los criterios que no desea utilizar.");
        System.out.print("Edad inicial (vacío si no aplica): ");
        String inicialTexto = teclado.nextLine().trim();
        System.out.print("Edad final (vacío si no aplica): ");
        String finalTexto = teclado.nextLine().trim();
        System.out.print("Diagnóstico: ");
        String diagnostico = teclado.nextLine().trim();
        System.out.print("Género: ");
        String genero = teclado.nextLine().trim();
        System.out.print("Medicamento: ");
        String medicamento = teclado.nextLine().trim();
        Integer inicial = inicialTexto.isEmpty() ? null : Integer.valueOf(inicialTexto);
        Integer fin = finalTexto.isEmpty() ? null : Integer.valueOf(finalTexto);
        if ((inicial == null) != (fin == null)) {
            throw new IllegalArgumentException("Para filtrar por edad debe indicar ambas edades.");
        }
        if (inicial != null && inicial > fin) {
            throw new IllegalArgumentException("La edad inicial no puede superar la edad final.");
        }
        int cantidad = moduloBI.buscarPatrones(inicial, fin, diagnostico, genero, medicamento);
        System.out.println("\nParámetros de entrada:");
        System.out.println("Edad inicial: " + (inicial == null ? "No aplica" : inicial));
        System.out.println("Edad final: " + (fin == null ? "No aplica" : fin));
        System.out.println("Diagnóstico: " + (diagnostico.isEmpty() ? "No aplica" : diagnostico));
        System.out.println("Género: " + (genero.isEmpty() ? "No aplica" : genero));
        System.out.println("Medicamento: " + (medicamento.isEmpty() ? "No aplica" : medicamento));
        System.out.println("Resultado de búsqueda: " + cantidad + " pacientes.");
    }

    // Mendasje de bienvenida
    /** Muestra el mensaje de bienvenida. */
    public static void mostrarBienvenida() {

        System.out.println("----------------------------------------");
        System.out.println("          HOSPITAL SU SALUD");
        System.out.println("----------------------------------------");
        System.out.println();
        System.out.println("Bienvenido al Sistema de Gestion de Pacientes.");
        System.out.println("Este sistema permite gestionar la llegada");
        System.out.println("y atencion de los pacientes del hospital.");
        System.out.println();

        pausar();
    }

    //Submenu de llegada
    /** Muestra el submenu de llegada de pacientes. */
    public static void menuGestionarLlegada() {

        int opcion = 0;

        do {

            System.out.println("\n------------------------------------------");
            System.out.println("     GESTIONAR LLEGADA DE PACIENTES");
            System.out.println("------------------------------------------");
            System.out.println();
            System.out.println("1. Seleccionar Ficha");
            System.out.println("2. Atender Paciente");
            System.out.println("3. Abandonar Cola de Pacientes");
            System.out.println("4. Mostrar Fichas Pendientes");
            System.out.println("5. Mostrar Quejas Recibidas");
            System.out.println("6. Regresar al Menu Principal");
            System.out.println();
            System.out.print("Seleccione una opcion: ");

            opcion = leerOpcion();

            switch (opcion) {

                case 1:
                    seleccionarFicha();
                    break;

                case 2:
                    atenderPaciente();
                    break;

                case 3:
                    abandonarCola();
                    break;

                case 4:
                    mostrarFichasPendientes();
                    break;

                case 5:
                    mostrarQuejas();
                    break;

                case 6:
                    System.out.println();
                    System.out.println("Regresando al Menu Principal...");
                    break;

                default:
                    System.out.println();
                    System.out.println("Opcion invalida.");
                    System.out.println("Seleccione una opcion del 1 al 6.");
                    pausar();
                    break;
            }

        } while (opcion != 6);
    }

    // Seleccionar ficha
    /** Registra un paciente y le asigna su ficha. */
    public static void seleccionarFicha() {

        System.out.println("\n---------------------------------------");
        System.out.println("          SELECCIONAR FICHA");
        System.out.println("------------------------------------------");
        System.out.println();

        System.out.print("Tipo de paciente (1 = Regular, 2 = Preferencial): ");
        String tipo = teclado.nextLine().trim();

        if (!tipo.equals("1") && !tipo.equals("2")) {
            System.out.println();
            System.out.println("Tipo invalido.");
            pausar();
            return;
        }

        System.out.print("Cedula: ");
        String cedula = teclado.nextLine().trim();

        System.out.print("Nombre completo: ");
        String nombre = teclado.nextLine().trim();

        Pacientes paciente = new Pacientes();
        paciente.setCedula(cedula);
        paciente.setNombre(nombre);
        paciente.setPreferencial(tipo.equals("2"));

        gestionPacientes.registrarPaciente(paciente);

        System.out.println();
        System.out.println("Su número de ficha es la: " + paciente.getNumeroFicha());

        pausar();
    }

    /**
     * Atiende al siguiente paciente de la cola. Busca su expediente: si es
     * nuevo lo crea, si existe muestra sus datos. Solicita al doctor los datos
     * de la cita, el diagnostico y los medicamentos, y los guarda en el
     * expediente y en la bitacora del dia.
     */
    public static void atenderPaciente() {

        System.out.println("\n-------------------------------------");
        System.out.println("          ATENDER PACIENTE");
        System.out.println("-----------------------------------------");
        System.out.println();

        try {
            Pacientes atendido = gestionPacientes.atenderSiguiente();

            if (atendido == null) {
                System.out.println("No hay pacientes pendientes en ninguna cola.");
            } else {
                Timestamp fechaAtencion = new Timestamp(System.currentTimeMillis());
                Timestamp fechaLlegada = new Timestamp(atendido.getFechaLlegada().getTime());

                System.out.println("Ficha # " + atendido.getNumeroFicha() + " con cédula "
                        + atendido.getCedula() + " pasar a consulta médica.");
                System.out.println("Nombre: " + atendido.getNombre());
                System.out.println("Tipo: " + (atendido.isPreferencial() ? "Preferencial" : "Regular"));
                System.out.println("Cedula: " + atendido.getCedula());
                System.out.println("Llegada: " + fechaLlegada);
                System.out.println();

                // B1: buscar expediente
                Expediente expediente = gestionExpedientes.buscarExpediente(atendido.getCedula());
                if (expediente == null) {
                    System.out.println("Paciente " + atendido.getNombre() + " asiste a consulta por primera vez.");
                    System.out.println();
                    System.out.println("--- Datos del expediente ---");
                    System.out.print("Edad: ");
                    int edad = leerOpcion();
                    while (edad <= 0) {
                        System.out.print("Ingrese una edad valida: ");
                        edad = leerOpcion();
                    }
                    System.out.print("Genero: ");
                    String genero = teclado.nextLine().trim();
                    expediente = gestionExpedientes.crearExpediente(
                            atendido.getCedula(), atendido.getNombre(), edad, genero);
                } else {
                    System.out.println("--- Datos del paciente ---");
                    expediente.mostrarDatosPersonales();
                }
                System.out.println();

                System.out.println("--- Datos de la cita ---");
                System.out.print("Nombre del doctor: ");
                String doctor = teclado.nextLine().trim();
                System.out.print("Diagnostico: ");
                String diagnostico = teclado.nextLine().trim();
                System.out.println();

                System.out.println("--- Medicamentos prescritos ---");
                System.out.print("Cantidad de medicamentos: ");
                int cantidad = leerOpcion();
                while (cantidad < 0) {
                    System.out.print("Ingrese un numero valido: ");
                    cantidad = leerOpcion();
                }
                // B2: guardar la cita.
                expediente.getHistoricoCitas().insertar(new Cita(fechaAtencion, doctor, diagnostico));

                // B3: registrar cada medicamento directamente en su lista circular.
                int i = 1;
                while (i <= cantidad) {
                    System.out.print("Medicamento " + i + ": ");
                    String medicamento = teclado.nextLine().trim();
                    if (!medicamento.isEmpty()) {
                        expediente.getHistoricoMedicamentos().insertar(
                                new Medicamento(fechaAtencion, medicamento));
                    } else {
                        System.out.println("El nombre no puede quedar vacío.");
                        continue;
                    }
                    i++;
                }

                // B4: guardar en la bitacora
                gestionExpedientes.getBitacora().insertar(new RegistroBitacora(
                        atendido.getNumeroFicha(), atendido.getCedula(), atendido.getNombre(),
                        fechaLlegada, fechaAtencion));

                System.out.println();
                System.out.println("Paciente " + atendido.getNombre() + ", su cita ha concluido.");
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        pausar();
    }

    // Abandonar cola
    /** Retira una ficha de la cola y registra la queja. */
    public static void abandonarCola() {

        System.out.println("\n-------------------------------------------");
        System.out.println("       ABANDONAR COLA DE PACIENTES");
        System.out.println("-------------------------------------------");
        System.out.println();

        System.out.print("Numero de ficha: ");
        String ficha = teclado.nextLine().trim();

        System.out.print("Motivo del abandono: ");
        String motivo = teclado.nextLine().trim();

        String mensaje = gestionQuejas.abandonarCola(gestionPacientes, ficha, motivo);

        System.out.println();
        System.out.println(mensaje);

        pausar();
    }

    // Mostrar fichas
    /** Muestra las fichas pendientes de ambas colas. */
    public static void mostrarFichasPendientes() {

        System.out.println("\n-------------------------------------------");
        System.out.println("        FICHAS PENDIENTES");
        System.out.println("-------------------------------------------");
        System.out.println();

        System.out.println("[NARANJA] Pacientes Preferenciales:");
        gestionPacientes.mostrarColaPreferencia();

        System.out.println("[VERDE] Pacientes Regulares:");
        gestionPacientes.mostrarColaRegular();

        pausar();
    }

    // Mostrar quejas
    /** Muestra las quejas registradas en la pila. */
    public static void mostrarQuejas() {

        System.out.println("\n-------------------------------------------");
        System.out.println("          QUEJAS RECIBIDAS");
        System.out.println("-------------------------------------------");
        System.out.println();

        gestionQuejas.mostrarQuejas();

        pausar();
    }

    /**
     * Muestra la bitacora de citas del dia con colores segun el tiempo de
     * espera.
     */
    public static void consultarBitacora() {
        System.out.println("\n-------------------------------------------");
        System.out.println("       BITACORA DE CITAS DEL DIA");
        System.out.println("-------------------------------------------");
        System.out.println();
        gestionExpedientes.getBitacora().imprimir();
        pausar();
    }

    /**
     * Permite ver uno por uno los expedientes registrados, avanzando o
     * retrocediendo en la lista doble circular.
     */
    public static void consultarExpedientes() {
        ListaExpedientes lista = gestionExpedientes.getExpedientes();
        if (lista.estaVacia()) {
            System.out.println("\nNo hay expedientes registrados.");
            pausar();
            return;
        }
        NodoExpediente actual = lista.getCabeza();
        int opcion;
        do {
            Expediente e = actual.getExpediente();
            System.out.println("\n-------------------------------------------");
            System.out.println("       EXPEDIENTE UNICO DE PACIENTES");
            System.out.println("-------------------------------------------");
            e.mostrarDatosPersonales();
            System.out.println("Historico de citas:");
            e.getHistoricoCitas().imprimir();
            System.out.println("Historico de medicamentos:");
            e.getHistoricoMedicamentos().imprimir();
            System.out.println();
            System.out.println("1. Siguiente");
            System.out.println("2. Anterior");
            System.out.println("3. Regresar al Menu Principal");
            System.out.print("Seleccione una opcion: ");
            opcion = leerOpcion();
            if (opcion == 1) {
                actual = actual.getSiguiente();
            } else if (opcion == 2) {
                actual = actual.getAnterior();
            } else if (opcion != 3) {
                System.out.println("Opcion invalida.");
            }
        } while (opcion != 3);
    }

    //ayuda
    /** Muestra la versión, integrantes y guía de uso de los módulos. */
    public static void mostrarAyuda() {
        System.out.println("\n-------------------------------------------");
        System.out.println("                 AYUDA");
        System.out.println("-------------------------------------------");
        System.out.println("Sistema de Gestión de Pacientes - Hospital Su Salud");
        System.out.println("Versión 3.0 (Avance 3)");
        System.out.println("\nIntegrantes:");
        System.out.println("- Christian Andres Garcia Aguilar");
        System.out.println("- Victor Manuel Gonzalez Carballo");
        System.out.println("- Emily Maria Mora Vizcaino");
        System.out.println("- Javier de Jesus Sandi Mora");
        System.out.println("\nOpciones principales:");
        System.out.println("1. Gestionar llegada: seleccionar ficha, atender, abandonar, consultar colas y quejas.");
        System.out.println("2. Consultar la bitácora diaria con distintivo por tiempo de espera.");
        System.out.println("3. Consultar expedientes del avance 2 y navegar hacia adelante/atrás.");
        System.out.println("4. Cargar expedientes desde un archivo JSON al ABB.");
        System.out.println("5. BI: diagnósticos, segmentación, patrones y propuesta de valor.");
        System.out.println("6. Ayuda.");
        System.out.println("7. Salir.");
        System.out.println("\nEn el módulo de llegada, siga las instrucciones de cada opción.");
        System.out.println("Para el ABB, cargue primero el archivo JSON proporcionado por el profesor.");
        pausar();
    }

    // Salir del sistema
    /** Muestra el mensaje de salida del sistema. */
    public static void salirSistema() {

        System.out.println("\n-------------------------------------------");
        System.out.println("          HOSPITAL SU SALUD");
        System.out.println("-------------------------------------------");
        System.out.println();
        System.out.println("Gracias por utilizar el Sistema");
        System.out.println("de Gestion de Pacientes.");
        System.out.println();
        System.out.println("Hasta pronto.");
    }

    // Metodo para leer
    /**
     * Lee un numero entero validado desde el teclado.
     * @return numero ingresado
     */
    public static int leerOpcion() {

        while (!teclado.hasNextInt()) {

            System.out.println();
            System.out.println("Entrada invalida.");
            System.out.print("Ingrese un numero: ");

            teclado.next();
        }

        int opcion = teclado.nextInt();
        teclado.nextLine();

        return opcion;
    }

    // Metodo de pausar
    /** Espera a que el usuario presione Enter. */
    public static void pausar() {

        System.out.println();
        System.out.println("Presione Enter para continuar...");
        teclado.nextLine();
    }
}
