package ni.edu.uam.servicios;

import ni.edu.uam.interfaces.ProductoInterface;
import ni.edu.uam.modelos.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoServicio implements ProductoInterface {
    private List<Producto> productos;

    public ProductoServicio() {
        this.productos = new ArrayList<>();
    }

    @Override
    public void agregarProducto(String nombre, double precio, int cantidad) {
        this.productos.add(new Producto(nombre,cantidad,precio));

    }

    @Override
    public List<Producto> getProductos() {
        return productos;
    }
    public double getMonto(){
        double monto=0,total=0;
        for (Producto producto:productos){
            monto=producto.getPrecio()*producto.getCantidad();
            total+=monto;
        }
        return monto;
    }
}
