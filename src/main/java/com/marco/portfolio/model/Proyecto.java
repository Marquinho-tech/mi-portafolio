package com.marco.portfolio.model;

public class Proyecto {
    private String nombre;
    private String descripcion;
    private String imagen;
    private String link;

    public Proyecto() {}

    public Proyecto(String nombre, String descripcion, String imagen, String link) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = imagen;
        this.link = link;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
}