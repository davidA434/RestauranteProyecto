package org.example;

public class Postres extends ProductoBase{

    private String sabor;

    public Postres(int id, String nombre, double preciobase, CategoriaProducto categoria, String sabor){
        super(id, nombre, preciobase, categoria);
        this.sabor = sabor;
    }

    @Override
    public String ObtenerDescripcion() {
        return "Postre " + getNombre() + " tamaño " + sabor + " -$" + getPreciobase();
    }
}
