package ni.edu.uam.servicios;

import ni.edu.uam.interfaces.ProductoInterface;
import ni.edu.uam.modelos.Producto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ProductoServicio implements ProductoInterface {
    private List<Producto> productos;

    public ProductoServicio() {
        this.productos = new ArrayList<>();
    }

    @Override
    public void agregarProducto(String nombre, double precio, int cantidad) {
        this.productos.add(new Producto(nombre,precio,cantidad));

    }

    @Override
    public List<Producto> getProductos() {
        return productos;
    }

    @Override
    public boolean eliminarProducto(String nombre){
        return productos.removeIf(producto -> producto.getNombre().equalsIgnoreCase(nombre));
    }



    @Override
    public boolean editarProducto(String nombre, String nombre_nuevo, double precio_nuevo, int cantidad_nueva) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                producto.setNombre(nombre_nuevo);
                producto.setPrecio(precio_nuevo);
                producto.setCantidad(cantidad_nueva);
                return true;
            }
        }
        return false;
    }



    @Override
    public boolean buscarProducto(String nombre) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    public double getMonto(){
        double monto=0,total=0;
        for (Producto producto:productos){
            total=producto.getPrecio()*producto.getCantidad();
            monto+=total;
        }
        return monto;
    }
    public boolean editarNombreProducto(String nombre, String nombreNuevo) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                producto.setNombre(nombreNuevo);
                return true;
            }
        }
        return false;
    }

    public boolean editarPrecioProducto(String nombre, double precioNuevo) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                producto.setPrecio(precioNuevo);
                return true;
            }
        }
        return false;
    }

    public boolean editarCantidadProducto(String nombre, int cantidadNueva) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                producto.setCantidad(cantidadNueva);
                return true;
            }
        }
        return false;
    }
    public StringBuilder getFactura(){
        StringBuilder mensaje=new StringBuilder();
        mensaje.append("Factura");
        mensaje.append("\n");
        for(Producto prod:productos){
            mensaje.append(prod.getNombre());
            mensaje.append(" | ");
            mensaje.append(prod.getPrecio());
            mensaje.append(" | ");
            mensaje.append(prod.getCantidad());
            mensaje.append(" | ");
            mensaje.append(prod.getCantidad()*prod.getPrecio());
            mensaje.append("\n");

        }
        mensaje.append(this.getMonto());
        return mensaje;
    }
}
