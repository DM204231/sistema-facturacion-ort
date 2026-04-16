package ort.da.sistemafacturas.servicios;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Producto;
import ort.da.sistemafacturas.modelo.Proveedor;

public class ServicioStock {

    private static volatile ServicioStock instancia;

    @Getter
    private List<Producto> productos;
    @Getter
    private List<Proveedor> proveedores;

    private ServicioStock() {
        productos = new ArrayList<>();
        proveedores = new ArrayList<>();
    }

    public static ServicioStock getInstancia() {
        if (instancia == null) {
            synchronized (ServicioStock.class) {
                if (instancia == null) {
                    instancia = new ServicioStock();
                }
            }
        }
        return instancia;
    }

    public void agregar(Producto producto) {
        productos.add(producto);
        producto.agregarAProveedor();
    }

    public void agregar(Proveedor proveedor) {
        proveedores.add(proveedor);
    }

    public Producto productoMasBarato() {
        Producto masBarato = null;
        for (Producto p : productos) {
            if (masBarato == null)
                masBarato = p;
            else if (p.getPrecio() < masBarato.getPrecio())
                masBarato = p;
        }
        return masBarato;
    }
}
