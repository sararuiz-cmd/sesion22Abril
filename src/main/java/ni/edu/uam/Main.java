package ni.edu.uam;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.ProductoServicio;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductoServicio productos=new ProductoServicio();
        double monto=0,total=0;
        productos.agregarProducto("Cafe",40,3);
        productos.agregarProducto("Tajadas con queso",60,3);

        System.out.println("Factura");
        System.out.println(productos.getProductos());
        System.out.println("Total a pagar: "+productos.getMonto());

    }
}