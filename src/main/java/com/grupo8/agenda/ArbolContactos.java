package com.grupo8.agenda;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;

/** Árbol binario de búsqueda ordenado por nombre normalizado. */
public class ArbolContactos {
    private static class Nodo {
        Contacto contacto;
        Nodo izquierda, derecha;
        Nodo(Contacto contacto) { this.contacto = contacto; }
    }

    private Nodo raiz;

    private String clave(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").toLowerCase();
    }

    public void insertar(Contacto contacto) {
        raiz = insertarRec(raiz, contacto);
    }

    private Nodo insertarRec(Nodo actual, Contacto contacto) {
        if (actual == null) return new Nodo(contacto);
        int cmp = clave(contacto.getNombre()).compareTo(clave(actual.contacto.getNombre()));
        if (cmp < 0) actual.izquierda = insertarRec(actual.izquierda, contacto);
        else if (cmp > 0) actual.derecha = insertarRec(actual.derecha, contacto);
        else {
            // Permite nombres repetidos: el teléfono desempata el orden.
            if (contacto.getTelefono().compareTo(actual.contacto.getTelefono()) < 0)
                actual.izquierda = insertarRec(actual.izquierda, contacto);
            else actual.derecha = insertarRec(actual.derecha, contacto);
        }
        return actual;
    }

    public List<Contacto> listarOrdenados() {
        List<Contacto> resultado = new ArrayList<>();
        inOrden(raiz, resultado);
        return resultado;
    }

    private void inOrden(Nodo nodo, List<Contacto> salida) {
        if (nodo == null) return;
        inOrden(nodo.izquierda, salida);
        salida.add(nodo.contacto);
        inOrden(nodo.derecha, salida);
    }

    public List<Contacto> buscarPorNombre(String nombre) {
        String buscado = clave(nombre);
        List<Contacto> encontrados = new ArrayList<>();
        for (Contacto c : listarOrdenados()) {
            if (clave(c.getNombre()).contains(buscado)) encontrados.add(c);
        }
        return encontrados;
    }
}
