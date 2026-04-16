package ort.da.sistemafacturas.servicios;

import java.util.ArrayList;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Cliente;
import ort.da.sistemafacturas.modelo.Factura;
import ort.da.sistemafacturas.modelo.Producto;

public class ServicioFacturas {

    private static ServicioFacturas instancia;

    @Getter
    private ArrayList<Factura> facturas;

    public static ServicioFacturas getInstancia() {
        if (instancia == null) {
            synchronized (ServicioFacturas.class) {
                if (instancia == null) {
                    instancia = new ServicioFacturas();
                }
            }
        }
        return instancia;
    }

    private ServicioFacturas() {
        facturas = new ArrayList<>();
    }

    public void agregar(Factura f) {
        facturas.add(f);

    }

    public boolean clienteComproProducto(Cliente cliente, Producto producto) {
        for (Factura f : facturas) {
            if (f.getCliente() == cliente && f.tieneProducto(producto)) {
                return true;
            }
        }
        return false;
    }

    public float clienteGastoEn(Cliente cliente, Producto producto) {
        float total = 0;
        for (Factura f : facturas) {
            if (f.getCliente() == cliente) {
                total += f.totalGastoEn(producto);
            }
        }
        return total;
    }

}
