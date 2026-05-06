package org.example;

public abstract class ProductoBase {
    private int id;
    private String nombre;
    private double preciobase;
    private CategoriaProducto categoria;



    public abstract String ObtenerDescripcion();

    public ProductoBase(int id, String nombre, double preciobase, CategoriaProducto categoria){
        this.id = id;
        this.nombre = nombre;
        this.preciobase = preciobase;
        this.categoria = categoria;
    }

    public int getId() {
        return this.id;
    }
    public String getNombre(){
        return this.nombre;
    }

    public double getPreciobase() {
        return this.preciobase;
    }
    public CategoriaProducto getCategoria(){
        return this.categoria;
    }

}
