package ort.da.sistemafacturas.servicios;

import java.util.ArrayList;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Cliente;
import ort.da.sistemafacturas.modelo.Producto;

public class ServicioClientes {

    private static ServicioClientes instancia;

    @Getter
    private ArrayList<Cliente> clientes;

    public static ServicioClientes getInstancia() {
        if (instancia == null) {
            synchronized (ServicioClientes.class) {
                if (instancia == null) {
                    instancia = new ServicioClientes();
                }
            }
        }
        return instancia;
    }

    private ServicioClientes() {
        clientes = new ArrayList<>();
    }

    public void agregar(Cliente c) {
        clientes.add(c);
    }

    public ArrayList<Cliente> clientesNoCompraronProductoMasBarato() {
        ArrayList<Cliente> resultado = new ArrayList<>();
        Producto masBarato = ServicioStock.getInstancia().productoMasBarato();
        for (Cliente cliente : clientes) {
            if (!ServicioFacturas.getInstancia().clienteComproProducto(cliente, masBarato)) {
                resultado.add(cliente);
            }

        }
        return resultado;
    }

    public Cliente clienteGastoMasEn(Producto producto) {
        Cliente mayor = null;
        float gasto, gastoMayor = -1;
        for (Cliente cliente : clientes) {
            gasto = ServicioFacturas.getInstancia().clienteGastoEn(cliente, producto);
            if (gasto > gastoMayor) {
                gastoMayor = gasto;
                mayor = cliente;

            }
        }
        return mayor;
    }

    public ArrayList<Cliente> clientesGastaronMasDeEn(float monto, Producto producto) {
        ArrayList<Cliente> resultado = new ArrayList<>();
        for (Cliente c : clientes) {
            if (ServicioFacturas.getInstancia().clienteGastoEn(c, producto) > monto) {
                resultado.add(c);
            }
        }
        return resultado;
    }

}
