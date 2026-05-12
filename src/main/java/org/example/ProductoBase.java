package org.example;

public abstract class ProductoBase implements IGestionarStock {
    private int id;
    private String nombre;
    private double preciobase;
    private CategoriaProducto categoria;
    private int cantidad;

    @Override
    public void reducirStock(int cantidad) {
        this.cantidad -= cantidad;
    }

    @Override
    public boolean verificarDisponibilidad() {
        return cantidad > 0;
    }

    public abstract String ObtenerDescripcion();

    public ProductoBase(int id, String nombre, double preciobase, CategoriaProducto categoria, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.preciobase = preciobase;
        this.categoria = categoria;
        this.cantidad = cantidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPreciobase() {
        return this.preciobase;
    }

    public CategoriaProducto getCategoria() {
        return this.categoria;
    }

    public void descontarCantidad(int cantidadVendida) {
        this.cantidad -= cantidadVendida;
    }

}

