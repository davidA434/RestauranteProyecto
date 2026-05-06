package org.example;

public class Vino extends ProductoBase {

    private String tipo;

    public Vino(int id, String nombre, double preciobase, CategoriaProducto categoria, String tipo) {
        super(id, nombre, preciobase, categoria);
        this.tipo = tipo;
    }

    @Override
    public String ObtenerDescripcion() {
        return "Vino " + getNombre() + " tamaño " + tipo + " -$" + getPreciobase();
    }
}
