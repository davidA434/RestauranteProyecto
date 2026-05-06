package org.example;

public class Entradas extends ProductoBase{

    public Entradas(int id, String nombre, double preciobase, CategoriaProducto categoria) {
        super(id, nombre, preciobase, categoria);
    }


    @Override
    public String ObtenerDescripcion() {
        return "Entrada " + getNombre() + " -$" + getPreciobase();
    }
}
