package org.example;

import java.util.ArrayList;

public class Venta implements ICalculable {
    private String estadoVenta = "activa";
    private double total = 0;
    public ArrayList<ProductoBase> productos = new ArrayList<>();

    public String getEstadoVenta() {
        return estadoVenta;
    }

    public void setEstadoVenta(String estadoVenta) {
        this.estadoVenta = estadoVenta;
    }


    @Override
    public double calcularTotal() {
        for (int i = 0; i < productos.size(); i++) {
            ProductoBase producto = productos.get(i);
            total += producto.getPreciobase();
        }
        return total;
    }

}
