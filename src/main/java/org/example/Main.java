package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner sc;

    public static void main(String[] args) {


        ProductoBase productoB = new Entradas(1, "Bruschettas Clásicas",4.8, CategoriaProducto.ENTRADA);
        ProductoBase productoB1 = new Entradas(2, "Caprese", 5, CategoriaProducto.ENTRADA);
        ProductoBase productoB2 = new Entradas(3, "Caponata", 7.4, CategoriaProducto.ENTRADA);
        ProductoBase productoB3 = new Entradas(4, "Panzerotti", 6, CategoriaProducto.ENTRADA);
        ProductoBase productoB4 = new Pizza(5, "Pizza Margherita", 10, CategoriaProducto.PLATO_FUERTE, "Grande");
        ProductoBase productoB5 = new Pizza(0, "Pizza Napoletana", 8.5, CategoriaProducto.PLATO_FUERTE, "Mediano");;
        ProductoBase productoB6 = new Pizza(6, "Pizza Marinara", 12, CategoriaProducto.PLATO_FUERTE, "Grande");
        ProductoBase productoB7 = new Pizza(7, "Pizza Romana", 6, CategoriaProducto.PLATO_FUERTE, "Pequeña");
        ProductoBase productoB8 = new Pizza(8, "Pizza Quattro Formaggi", 7.5, CategoriaProducto.PLATO_FUERTE, "Mediano");
        ProductoBase productoB9 = new Pizza(9, "Pizza Capricciosa", 5.5, CategoriaProducto.PLATO_FUERTE, "Pequeña");
        ProductoBase productoB10 = new Vino(10, "Pinot Noir", 9, CategoriaProducto.BEBIDA, "Vino Tinto");
        ProductoBase productoB11 = new Vino(11, "Merlot", 10, CategoriaProducto.BEBIDA, "Vino Tinto");
        ProductoBase productoB12 = new Vino(12, "Malbec", 8, CategoriaProducto.BEBIDA, "Vino Tinto");
        ProductoBase productoB13 = new Vino(13, "Sauvignon Blanc", 12, CategoriaProducto.BEBIDA, "Vino Blanco");
        ProductoBase productoB14 = new Vino(14, "Pinot Grigio", 11.5, CategoriaProducto.BEBIDA, "Vino Blanco");
        ProductoBase productoB15 = new Postres(15,"Tiramisú", 13.5, CategoriaProducto.POSTRE, "Cafe");
        ProductoBase productoB16 = new Postres(16,"Gelato", 10.5, CategoriaProducto.POSTRE, "Pistacho");
        ProductoBase productoB17 = new Postres(17,"Amaretti", 9.5, CategoriaProducto.POSTRE, "Agridulce");


        ArrayList<ProductoBase> productos = new ArrayList<>();
        productos.add(productoB);
        productos.add(productoB1);
        productos.add(productoB2);
        productos.add(productoB3);
        productos.add(productoB4);
        productos.add(productoB5);
        productos.add(productoB6);
        productos.add(productoB7);
        productos.add(productoB8);
        productos.add(productoB9);
        productos.add(productoB10);
        productos.add(productoB11);
        productos.add(productoB12);
        productos.add(productoB13);
        productos.add(productoB14);
        productos.add(productoB15);
        productos.add(productoB16);
        productos.add(productoB17);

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
                        ProductoBase p = productos.get(i);
                        System.out.println("——————————————————————————————————");
                        System.out.println("Indice: " + i);
                        System.out.println("Nombre: " + p.getNombre());
                        System.out.println("Precio: $" + p.getPreciobase());
                        System.out.println("Categoria: " + p.getCategoria());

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

                    }
                    break;
                case 3:



                    break;
                case 4:


                    break;
                case 5:


                    break;


            }


        }

    }

    static {
        sc = new Scanner(System.in);
    }
}