# Grupo 8 - Agenda de Contactos Inteligente

## Requisitos
- Apache NetBeans 17 o superior.
- JDK 17 o superior.

## Abrir en NetBeans
1. Descomprima `Grupo8_AgendaContactos_NetBeans.zip`.
2. Abra NetBeans.
3. Seleccione **File > Open Project**.
4. Elija la carpeta `Grupo8_AgendaContactos_NetBeans`.
5. Espere a que NetBeans reconozca el proyecto Maven.
6. Ejecute `com.grupo8.agenda.Main` con **Run Project**.

## Funcionalidades
- Registrar contactos (nombre, teléfono, correo y categoría).
- Buscar por nombre o teléfono.
- Modificar y eliminar contactos.
- Listar contactos ordenados alfabéticamente.
- Filtrar por Familia, Trabajo, Estudios u Otros.
- Validar teléfono, correo y campos obligatorios.
- Incluye cuatro contactos de demostración.

## Estructuras de datos
- `HashMap<String, Contacto>`: índice por teléfono para búsqueda directa.
- `ArrayList<Contacto>`: colección dinámica de contactos.
- Árbol binario de búsqueda propio (`ArbolContactos`): organiza por nombre y permite recorrido inorden A-Z.
- Búsqueda por nombre: recorre el resultado ordenado y encuentra coincidencias parciales.

## Archivos principales
- `Contacto.java`: entidad de datos.
- `AgendaContactos.java`: operaciones y estructuras.
- `ArbolContactos.java`: árbol binario de búsqueda.
- `Main.java`: menú e interacción por consola.

## Nota
Los datos se mantienen en memoria mientras el programa está ejecutándose. Al cerrar la aplicación, los datos agregados durante esa sesión no se guardan en un archivo o base de datos; la carga de demostración vuelve a ejecutarse al iniciar.
