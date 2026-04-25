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
        String nombre,nombre_nuevo;
        int cantidad,cantidad_nueva;
        double precio,precio_nuevo;
        do{
            opcion=Integer.parseInt(JOptionPane.showInputDialog(null,"====Menu de opciones====\n" +
                    "Seleccione una opcion\n" +
                    "1. Agregar producto\n" +
                    "2. Mostrar Producto\n" +
                    "3. Buscar producto\n" +
                    "4. Eliminar Producto\n" +
                    "5. Editar producto\n" +
                    "6. Salir"));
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
                    nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto");
                    JOptionPane.showMessageDialog(null, productos.buscarProducto(nombre));
                    break;
                case 4:
                    nombre=JOptionPane.showInputDialog(null,"Ingrese el nombre: ");
                    boolean eliminado= productos.eliminarProducto(nombre);
                    if(eliminado){
                        JOptionPane.showMessageDialog(null,"Producto eliminado");
                    }else {
                        JOptionPane.showMessageDialog(null,"Problemas al eliminar producto...");
                    }
                    break;
                case 5:
                    nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del producto a modificar:");

                    int opcionEditar = Integer.parseInt(JOptionPane.showInputDialog(null,
                            "¿Qué desea modificar?\n" +
                                    "1. Nombre\n" +
                                    "2. Precio\n" +
                                    "3. Cantidad\n" +
                                    "4. Todo"));

                    boolean editado = false;

                    switch (opcionEditar) {
                        case 1:
                            nombre_nuevo = JOptionPane.showInputDialog(null, "Ingrese el nuevo nombre:");
                            editado = productos.editarNombreProducto(nombre, nombre_nuevo);
                            break;

                        case 2:
                            precio_nuevo = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el nuevo precio:"));
                            editado = productos.editarPrecioProducto(nombre, precio_nuevo);
                            break;

                        case 3:
                            cantidad_nueva = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la nueva cantidad:"));
                            editado = productos.editarCantidadProducto(nombre, cantidad_nueva);
                            break;

                        case 4:
                            nombre_nuevo = JOptionPane.showInputDialog(null, "Ingrese el nuevo nombre:");
                            precio_nuevo = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el nuevo precio:"));
                            cantidad_nueva = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la nueva cantidad:"));

                            editado = productos.editarProducto(nombre, nombre_nuevo, precio_nuevo, cantidad_nueva);
                            break;

                        default:
                            JOptionPane.showMessageDialog(null, "Opción inválida");
                    }

                    if (editado) {
                        JOptionPane.showMessageDialog(null, "Producto editado correctamente");
                    } else {
                        JOptionPane.showMessageDialog(null, "Producto no encontrado o no se pudo editar");
                    }
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null,"Saliendo del sistema...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opcion invalida");

            }

        }while (opcion!=6);


    }
}