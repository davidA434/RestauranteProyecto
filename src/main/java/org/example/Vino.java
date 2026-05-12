package org.example;

public class Vino extends ProductoBase {

    private String tipo;

    public Vino(int id, String nombre, double preciobase, CategoriaProducto categoria, String tipo, int cantidad) {
        super(id, nombre, preciobase, categoria, cantidad);
        this.tipo = tipo;
    }

    @Override
    public String ObtenerDescripcion() {
        return "Vino " + getNombre() + tipo + " -$" + getPreciobase();
    }
}
