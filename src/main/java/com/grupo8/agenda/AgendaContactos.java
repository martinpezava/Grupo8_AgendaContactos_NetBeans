package com.grupo8.agenda;

import java.util.*;

/** Administra contactos con HashMap, ArrayList y árbol binario de búsqueda. */
public class AgendaContactos {
    private final Map<String, Contacto> porTelefono = new HashMap<>();
    private final List<Contacto> contactos = new ArrayList<>();
    private ArbolContactos arbol = new ArbolContactos();

    public boolean agregar(Contacto c) {
        if (porTelefono.containsKey(c.getTelefono())) return false;
        porTelefono.put(c.getTelefono(), c);
        contactos.add(c);
        arbol.insertar(c);
        return true;
    }

    public Contacto buscarTelefono(String telefono) {
        return porTelefono.get(telefono.trim());
    }

    public List<Contacto> buscarNombre(String nombre) {
        return arbol.buscarPorNombre(nombre);
    }

    public boolean eliminar(String telefono) {
        Contacto eliminado = porTelefono.remove(telefono.trim());
        if (eliminado == null) return false;
        contactos.remove(eliminado);
        reconstruirArbol();
        return true;
    }

    public boolean modificar(String telefonoActual, Contacto actualizado) {
        Contacto anterior = porTelefono.get(telefonoActual.trim());
        if (anterior == null) return false;
        String nuevoTelefono = actualizado.getTelefono();
        if (!telefonoActual.trim().equals(nuevoTelefono) && porTelefono.containsKey(nuevoTelefono))
            return false;

        contactos.remove(anterior);
        porTelefono.remove(telefonoActual.trim());
        contactos.add(actualizado);
        porTelefono.put(nuevoTelefono, actualizado);
        reconstruirArbol();
        return true;
    }

    public List<Contacto> listarOrdenados() {
        return arbol.listarOrdenados();
    }

    public List<Contacto> porCategoria(String categoria) {
        List<Contacto> resultado = new ArrayList<>();
        for (Contacto c : contactos)
            if (c.getCategoria().equalsIgnoreCase(categoria.trim())) resultado.add(c);
        resultado.sort(Comparator.comparing(Contacto::getNombre, String.CASE_INSENSITIVE_ORDER));
        return resultado;
    }

    public int cantidad() { return contactos.size(); }

    private void reconstruirArbol() {
        arbol = new ArbolContactos();
        for (Contacto c : contactos) arbol.insertar(c);
    }
}
