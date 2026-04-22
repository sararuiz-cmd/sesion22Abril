package ni.edu.uam;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.ProductoServicio;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductoServicio productos=new ProductoServicio();
        double monto=0,total=0;
        int opcion;
        String nombre;
        int cantidad;
        double precio;
        do{
            opcion=Integer.parseInt(JOptionPane.showInputDialog(null,"====Menu de opciones====\n" +
                    "Seleccione una opcion\n" +
                    "1. Agregar producto\n" +
                    "2. Mostrar Producto\n" +
                    "3. Salir"));
            switch (opcion){
                case 1:
                    nombre=JOptionPane.showInputDialog(null,"Ingrese el nombre del producto");
                    precio=Double.parseDouble(JOptionPane.showInputDialog(null,"Ingrese el precio: "));
                    cantidad=Integer.parseInt(JOptionPane.showInputDialog(null,"Ingrese cantidad: "));
                    productos.agregarProducto(nombre,precio,cantidad);
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null,productos.getFactura());
                    break;
                case 3:
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opcion invalida");

            }

        }while (opcion!=3);


    }
}