package com.grupo8.agenda;

import java.util.List;
import java.util.Scanner;

/** Punto de entrada de Agenda de Contactos Inteligente - Grupo 8. */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final AgendaContactos agenda = new AgendaContactos();

    public static void main(String[] args) {
        cargarEjemplos();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1 -> agregar();
                case 2 -> buscar();
                case 3 -> modificar();
                case 4 -> eliminar();
                case 5 -> mostrar(agenda.listarOrdenados(), "CONTACTOS ORDENADOS A-Z");
                case 6 -> clasificar();
                case 7 -> System.out.println("Total de contactos registrados: " + agenda.cantidad());
                case 0 -> System.out.println("Gracias por utilizar la Agenda Inteligente.");
                default -> System.out.println("Opcion no valida. Intente nuevamente.");
            }
            if (opcion != 0) pausa();
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n==============================================");
        System.out.println("       AGENDA DE CONTACTOS INTELIGENTE");
        System.out.println("                 GRUPO 8");
        System.out.println("==============================================");
        System.out.println("1. Registrar contacto");
        System.out.println("2. Buscar por nombre o telefono");
        System.out.println("3. Modificar contacto");
        System.out.println("4. Eliminar contacto");
        System.out.println("5. Mostrar todos (orden A-Z)");
        System.out.println("6. Clasificar por categoria");
        System.out.println("7. Mostrar cantidad de contactos");
        System.out.println("0. Salir");
        System.out.println("----------------------------------------------");
    }

    private static void agregar() {
        System.out.println("\n--- REGISTRAR CONTACTO ---");
        String nombre = leerTexto("Nombre completo: ");
        String telefono = leerTelefono("Telefono (solo numeros, 7 a 15 digitos): ");
        String correo = leerCorreo("Correo electronico: ");
        String categoria = leerCategoria("Categoria (Familia/Trabajo/Estudios/Otros): ");
        if (agenda.agregar(new Contacto(nombre, telefono, correo, categoria)))
            System.out.println("Contacto registrado correctamente.");
        else System.out.println("Ya existe un contacto con ese telefono.");
    }

    private static void buscar() {
        System.out.println("\n--- BUSCAR CONTACTO ---");
        System.out.println("1. Por nombre");
        System.out.println("2. Por telefono");
        int tipo = leerEntero("Opcion: ");
        if (tipo == 1) {
            List<Contacto> r = agenda.buscarNombre(leerTexto("Nombre o parte del nombre: "));
            mostrar(r, "RESULTADOS DE BUSQUEDA");
        } else if (tipo == 2) {
            Contacto c = agenda.buscarTelefono(leerTexto("Telefono: "));
            if (c == null) System.out.println("No se encontro el contacto.");
            else mostrar(List.of(c), "CONTACTO ENCONTRADO");
        } else System.out.println("Tipo de busqueda no valido.");
    }

    private static void modificar() {
        System.out.println("\n--- MODIFICAR CONTACTO ---");
        String actual = leerTexto("Ingrese el telefono actual del contacto: ");
        Contacto existente = agenda.buscarTelefono(actual);
        if (existente == null) {
            System.out.println("No se encontro el contacto.");
            return;
        }
        System.out.println("Datos actuales: " + existente);
        String nombre = leerTexto("Nuevo nombre: ");
        String telefono = leerTelefono("Nuevo telefono: ");
        String correo = leerCorreo("Nuevo correo: ");
        String categoria = leerCategoria("Nueva categoria (Familia/Trabajo/Estudios/Otros): ");
        boolean ok = agenda.modificar(actual, new Contacto(nombre, telefono, correo, categoria));
        System.out.println(ok ? "Contacto actualizado correctamente."
                              : "No se pudo actualizar: el telefono ya esta registrado.");
    }

    private static void eliminar() {
        System.out.println("\n--- ELIMINAR CONTACTO ---");
        String telefono = leerTexto("Telefono del contacto a eliminar: ");
        System.out.println(agenda.eliminar(telefono)
                ? "Contacto eliminado correctamente." : "No se encontro el contacto.");
    }

    private static void clasificar() {
        System.out.println("\n--- CLASIFICAR CONTACTOS ---");
        String categoria = leerCategoria("Categoria (Familia/Trabajo/Estudios/Otros): ");
        mostrar(agenda.porCategoria(categoria), "CONTACTOS: " + categoria.toUpperCase());
    }

    private static void mostrar(List<Contacto> lista, String titulo) {
        System.out.println("\n--- " + titulo + " ---");
        if (lista.isEmpty()) {
            System.out.println("No hay contactos para mostrar.");
            return;
        }
        System.out.printf("%-24s | %-15s | %-30s | %s%n", "NOMBRE", "TELEFONO", "CORREO", "CATEGORIA");
        System.out.println("-".repeat(100));
        for (Contacto c : lista) System.out.println(c);
        System.out.println("Total mostrado: " + lista.size());
    }

    private static String leerTexto(String mensaje) {
        String valor;
        do {
            System.out.print(mensaje);
            valor = sc.nextLine().trim();
            if (valor.isEmpty()) System.out.println("Este campo es obligatorio.");
        } while (valor.isEmpty());
        return valor;
    }

    private static String leerTelefono(String mensaje) {
        while (true) {
            String t = leerTexto(mensaje);
            if (t.matches("[0-9]{7,15}")) return t;
            System.out.println("Telefono invalido: ingrese entre 7 y 15 digitos.");
        }
    }

    private static String leerCorreo(String mensaje) {
        while (true) {
            String c = leerTexto(mensaje);
            if (c.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) return c;
            System.out.println("Correo invalido. Ejemplo: usuario@correo.com");
        }
    }

    private static String leerCategoria(String mensaje) {
        while (true) {
            String c = leerTexto(mensaje);
            if (c.equalsIgnoreCase("familia") || c.equalsIgnoreCase("trabajo")
                    || c.equalsIgnoreCase("estudios") || c.equalsIgnoreCase("otros"))
                return normalizarCategoria(c);
            System.out.println("Use Familia, Trabajo, Estudios u Otros.");
        }
    }

    private static String normalizarCategoria(String c) {
        return c.substring(0, 1).toUpperCase() + c.substring(1).toLowerCase();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String dato = sc.nextLine().trim();
            try { return Integer.parseInt(dato); }
            catch (NumberFormatException e) { System.out.println("Ingrese un numero valido."); }
        }
    }

    private static void cargarEjemplos() {
        agenda.agregar(new Contacto("Andrea Torres", "987654321", "andrea@gmail.com", "Familia"));
        agenda.agregar(new Contacto("Carlos Mendoza", "912345678", "carlos@empresa.com", "Trabajo"));
        agenda.agregar(new Contacto("Lucia Ramirez", "998877665", "lucia@utp.edu.pe", "Estudios"));
        agenda.agregar(new Contacto("Jose Paredes", "955443322", "jose@gmail.com", "Familia"));
    }

    private static void pausa() {
        System.out.println("\nPresione ENTER para continuar...");
        sc.nextLine();
    }
}
