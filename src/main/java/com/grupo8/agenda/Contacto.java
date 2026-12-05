package com.grupo8.agenda;

/** Representa un contacto personal. */
public class Contacto {
    private String nombre;
    private String telefono;
    private String correo;
    private String categoria;

    public Contacto(String nombre, String telefono, String correo, String categoria) {
        this.nombre = nombre.trim();
        this.telefono = telefono.trim();
        this.correo = correo.trim();
        this.categoria = categoria.trim();
    }

    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getCategoria() { return categoria; }

    public void setNombre(String nombre) { this.nombre = nombre.trim(); }
    public void setTelefono(String telefono) { this.telefono = telefono.trim(); }
    public void setCorreo(String correo) { this.correo = correo.trim(); }
    public void setCategoria(String categoria) { this.categoria = categoria.trim(); }

    @Override
    public String toString() {
        return String.format("%-24s | %-15s | %-30s | %s",
                nombre, telefono, correo, categoria);
    }
}
