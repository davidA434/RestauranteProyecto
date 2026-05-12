package org.example;

public class Pizza extends ProductoBase {

    private String tamanio;

    public Pizza(int id, String nombre, double preciobase, CategoriaProducto categoria, String tamanio, int cantidad) {
        super(id, nombre, preciobase, categoria, cantidad);
        this.tamanio = tamanio;
    }


    @Override
    public String ObtenerDescripcion() {
        return "Pizza " + getNombre() + " tamaño " + tamanio + " -$" + getPreciobase();
    }


}
