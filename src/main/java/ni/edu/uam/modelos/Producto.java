package ni.edu.uam.modelos;

import java.util.Objects;

public class Producto {
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto() {
    }

    public Producto(String nombre, double precio,int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return cantidad == producto.cantidad && Double.compare(precio, producto.precio) == 0 && Objects.equals(nombre, producto.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, cantidad, precio);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Producto\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Cantidad: ").append(cantidad).append("\n");
        sb.append("Precio: ").append(precio);
        return sb.toString();
    }
}
