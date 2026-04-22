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
        this.productos.add(new Producto(nombre,precio,cantidad));

    }

    @Override
    public List<Producto> getProductos() {
        return productos;
    }
    public double getMonto(){
        double monto=0,total=0;
        for (Producto producto:productos){
            total=producto.getPrecio()*producto.getCantidad();
            monto+=total;
        }
        return monto;
    }
    public StringBuilder getFactura(){
        StringBuilder mensaje=new StringBuilder();
        mensaje.append("Factua");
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
