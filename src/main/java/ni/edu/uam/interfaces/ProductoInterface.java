package ni.edu.uam.interfaces;

import ni.edu.uam.modelos.Producto;

import java.util.List;

public interface ProductoInterface {
    public void agregarProducto(String nombre,double precio,int cantidad);
    public List<Producto>getProductos();
    public boolean eliminarProducto(String nombre);
    public boolean editarProducto(String nombre, String nombre_nuevo, double precio_nuevo, int cantidad_nueva);
    public boolean buscarProducto(String nombre);
    public boolean editarNombreProducto(String nombre, String nombreNuevo);
    public boolean editarPrecioProducto(String nombre, double precioNuevo);
    public boolean editarCantidadProducto(String nombre, int cantidadNueva);

}
