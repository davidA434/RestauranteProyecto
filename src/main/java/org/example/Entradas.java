package org.example;

public class Entradas extends ProductoBase{

    public Entradas(int id, String nombre, double preciobase, CategoriaProducto categoria, int cantidad) {
        super(id, nombre, preciobase, categoria, cantidad);
    }


    @Override
    public String ObtenerDescripcion() {
        return "Entrada " + getNombre() + " -$" + getPreciobase();
    }
}
