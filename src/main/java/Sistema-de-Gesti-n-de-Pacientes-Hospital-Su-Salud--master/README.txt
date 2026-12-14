PROYECTO: Sistema de Gestión de Pacientes - Hospital Su Salud

PAQUETE JAVA:
com.mycompany.correcionesdeavancesjavierdejesussandimora

REQUISITOS:
- JDK 17 o superior.
- Apache NetBeans con soporte para proyectos Maven.

ABRIR EN NETBEANS:
1. Extraiga el archivo ZIP en una carpeta.
2. En NetBeans, seleccione Archivo > Abrir proyecto.
3. Seleccione la carpeta que contiene este archivo pom.xml.
4. Espere a que NetBeans cargue el proyecto.
5. Ejecute el proyecto. La clase principal es HospitalSuSalud.

NOTA:
Las clases Java del proyecto están dentro del paquete indicado arriba.
El proyecto se configuró para compilar con Java 17 y no requiere bibliotecas
externas adicionales.

CARGA JSON:
La opción de carga de expedientes acepta un arreglo JSON con objetos que tengan
los campos cedula, nombre, edad y genero. Ejemplo:
[
  {"cedula":"123","nombre":"Paciente Ejemplo","edad":30,"genero":"F"}
]
