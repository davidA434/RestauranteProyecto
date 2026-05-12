package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    static Scanner sc = new Scanner(System.in);
    static ArrayList<Venta> ventas = new ArrayList<>();


    public static void main(String[] args) {

        ArrayList<ProductoBase> productos = new ArrayList<>();
        productos.add(new Entradas(1, "Bruschettas Clásicas", 4.8, CategoriaProducto.ENTRADA, 20));
        productos.add(new Entradas(2, "Caprese", 5, CategoriaProducto.ENTRADA, 20));
        productos.add(new Entradas(3, "Caponata", 7.4, CategoriaProducto.ENTRADA, 20));
        productos.add(new Entradas(4, "Panzerotti", 6, CategoriaProducto.ENTRADA, 20));
        productos.add(new Pizza(5, "Pizza Margherita", 10, CategoriaProducto.PLATO_FUERTE, "Grande", 25));
        productos.add(new Pizza(6, "Pizza Napoletana", 8.5, CategoriaProducto.PLATO_FUERTE, "Mediano", 25));
        productos.add(new Pizza(7, "Pizza Marinara", 12, CategoriaProducto.PLATO_FUERTE, "Grande", 25));
        productos.add(new Pizza(8, "Pizza Romana", 6, CategoriaProducto.PLATO_FUERTE, "Pequeña", 25));
        productos.add(new Pizza(9, "Pizza Quattro Formaggi", 7.5, CategoriaProducto.PLATO_FUERTE, "Mediano", 25));
        productos.add(new Pizza(10, "Pizza Capricciosa", 5.5, CategoriaProducto.PLATO_FUERTE, "Pequeña", 25));
        productos.add(new Vino(11, "Pinot Noir", 9, CategoriaProducto.BEBIDA, "Vino Tinto", 30));
        productos.add(new Vino(12, "Merlot", 10, CategoriaProducto.BEBIDA, "Vino Tinto", 30));
        productos.add(new Vino(13, "Malbec", 8, CategoriaProducto.BEBIDA, "Vino Tinto", 30));
        productos.add(new Vino(14, "Sauvignon Blanc", 12, CategoriaProducto.BEBIDA, "Vino Blanco", 30));
        productos.add(new Vino(15, "Pinot Grigio", 11.5, CategoriaProducto.BEBIDA, "Vino Blanco", 30));
        productos.add(new Postres(16, "Tiramisú", 13.5, CategoriaProducto.POSTRE, "Cafe", 35));
        productos.add(new Postres(17, "Gelato", 10.5, CategoriaProducto.POSTRE, "Pistacho", 35));
        productos.add(new Postres(18, "Amaretti", 9.5, CategoriaProducto.POSTRE, "Agridulce", 35));

        int opcion = 0;


        while (opcion != 5) {
            System.out.println("1. Ver menú");
            System.out.println("2. Inventario");
            System.out.println("3. Nueva venta");
            System.out.println("4. Reporte");
            System.out.println("5. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    for (int i = 0; i < productos.size(); ++i) {
                        ProductoBase pb = productos.get(i);
                        System.out.println("—————————————————————————————");
                        System.out.println("Plato: " + pb.getNombre());
                        System.out.println("Precio: $" + pb.getPreciobase());
                        System.out.println("Tipo: " + pb.getCategoria());
                    }
                    break;

                case 2:
                    for (int i = 0; i < productos.size(); ++i) {
                        ProductoBase p = productos.get(i);
                        System.out.println("===================================");
                        System.out.println("ID: " + p.getId());
                        System.out.println("Nombre: " + p.getNombre());
                        System.out.println("Precio: $" + p.getPreciobase());
                        System.out.println("Categoria: " + p.getCategoria());
                        System.out.println("Cantidad: " + p.getCantidad());

                    }
                    break;

                case 3:
                    crearVenta(productos);

                    break;

                case 4:

                    double ganancias = 0;

                    System.out.println("====== REPORTE DE VENTA ======");

                    System.out.println("Ventas finales: " + ventas.size());

                    for (Venta v : ventas) {
                        ganancias += v.calcularTotal();
                    }
                    /*
                                      x += 5
                                      x = x + 5
                     */

                    System.out.println("Ganancias totales: $" + ganancias);
                    System.out.println("\n ————— Inventario actual —————");

                    for (ProductoBase p : productos) {
                        System.out.println(p.getNombre() +
                                " ——Stock: " + p.getCantidad());
                    }


                    break;

                case 5:
                    System.out.println("Saliendo...");


                    break;


            }


        }

    }

    public static void crearVenta(ArrayList<ProductoBase> menu) {
        Venta venta = new Venta();
        imprimirMenu(menu);
        int opcionMenu = 0;

        System.out.println("Inserte los indices de los platos a ordenar, (Separelos por coma)");
        String pedido = sc.next();
        int[] indices = Arrays.stream(pedido.split(",")).mapToInt(Integer::parseInt).toArray();


        int i = 0;
        while (i < indices.length) {
            ProductoBase prod = menu.get(indices[i] - 1);

            if (prod.verificarDisponibilidad()) {
                venta.productos.add(prod);
                prod.reducirStock(1);

                System.out.println("→ " + prod.getNombre() + " se agregó a la venta");
                System.out.println("Stock actual: " + prod.getCantidad());
            } else {
                System.out.println(prod.getNombre() + "sin stock");
            }


            i++;

        }
        Venta venta1 = new Venta();

        double totalFinal = venta.calcularTotal();

        System.out.println("Total: $" + totalFinal);

        ventas.add(venta);
    }

    private static void imprimirMenu(ArrayList<ProductoBase> menu) {

    }


}