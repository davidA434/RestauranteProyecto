package org.example;

public class Postres extends ProductoBase {

    private String sabor;

    public Postres(int id, String nombre, double preciobase, CategoriaProducto categoria, String sabor, int cantidad) {
        super(id, nombre, preciobase, categoria, cantidad);
        this.sabor = sabor;
    }

    @Override
    public String ObtenerDescripcion() {
        return "Postre " + getNombre() + sabor + " -$" + getPreciobase();
    }
}
