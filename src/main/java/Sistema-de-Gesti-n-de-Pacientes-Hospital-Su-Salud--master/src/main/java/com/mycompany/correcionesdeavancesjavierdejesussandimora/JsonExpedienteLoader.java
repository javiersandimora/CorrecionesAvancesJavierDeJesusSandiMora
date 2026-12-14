package com.mycompany.correcionesdeavancesjavierdejesussandimora;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Carga expedientes desde un archivo JSON sin dependencias externas.
 * Acepta un arreglo de objetos con las propiedades cedula, nombre, edad y genero.
 */
public class JsonExpedienteLoader {

    private static final Pattern OBJETO = Pattern.compile("\\{([^{}]*)\\}");
    private static final Pattern CAMPO = Pattern.compile(
            "\"(cedula|nombre|edad|genero)\"\\s*:\\s*(\"(?:\\\\.|[^\"\\\\])*\"|-?\\d+)",
            Pattern.CASE_INSENSITIVE);

    /**
     * Lee el archivo y agrega los expedientes válidos al árbol.
     * @param ruta ruta del archivo JSON
     * @param arbol árbol donde se insertarán los expedientes
     * @return cantidad de expedientes cargados
     * @throws IOException si no se puede leer el archivo
     */
    public int cargar(String ruta, ArbolExpedientes arbol) throws IOException {
        if (ruta == null || ruta.isBlank()) {
            throw new IllegalArgumentException("Debe indicar la ruta del archivo JSON.");
        }
        if (arbol == null) {
            throw new IllegalArgumentException("El árbol de expedientes no puede ser nulo.");
        }

        String json = Files.readString(Path.of(ruta), StandardCharsets.UTF_8);
        Matcher objetos = OBJETO.matcher(json);
        int cargados = 0;

        while (objetos.find()) {
            Matcher campos = CAMPO.matcher(objetos.group(1));
            String cedula = null;
            String nombre = null;
            String edadTexto = null;
            String genero = null;

            while (campos.find()) {
                String valor = campos.group(2);
                switch (campos.group(1).toLowerCase()) {
                    case "cedula" -> cedula = descomillar(valor);
                    case "nombre" -> nombre = descomillar(valor);
                    case "edad" -> edadTexto = valor;
                    case "genero" -> genero = descomillar(valor);
                    default -> { }
                }
            }

            if (cedula != null && !cedula.isBlank()
                    && nombre != null && edadTexto != null && genero != null) {
                try {
                    int edad = Integer.parseInt(edadTexto);
                    arbol.insertar(new Expediente(cedula, nombre, edad, genero));
                    cargados++;
                } catch (NumberFormatException ex) {
                    // Omite únicamente el registro cuya edad no sea numérica.
                }
            }
        }
        return cargados;
    }

    private String descomillar(String valor) {
        if (valor == null || valor.length() < 2
                || valor.charAt(0) != '"' || valor.charAt(valor.length() - 1) != '"') {
            return valor;
        }
        return valor.substring(1, valor.length() - 1)
                .replace("\\\"", "\"")
                .replace("\\\\", "\\")
                .replace("\\n", "\n")
                .replace("\\r", "\r")
                .replace("\\t", "\t");
    }
}
