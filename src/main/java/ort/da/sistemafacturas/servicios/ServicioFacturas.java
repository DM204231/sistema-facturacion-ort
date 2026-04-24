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

    private Factura facturaActual;
    private int proximoNumero;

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
        proximoNumero = 1;
    }

    public void agregar(Factura f) {
        facturas.add(f);
    }

    // ------------------------
    // TOTAL FACTURADO
    // ------------------------
    public float totalFacturado() {
        float total = 0;

        for (Factura f : facturas) {
            total += f.total();
        }

        return total;
    }

    // ------------------------
    // FACTURA ACTUAL
    // ------------------------
    public Factura getFacturaActual() {
        return facturaActual;
    }

    // ------------------------
    // INICIAR FACTURA
    // ------------------------
    public String iniciarFactura(String cedula) {

        if (facturaActual != null) {
            return "Debe finalizar la factura actual antes de iniciar otra";
        }

        Cliente cliente = ServicioClientes.getInstancia().buscarPorCedula(cedula);

        if (cliente == null) {
            return "No se pudo iniciar la factura, verifique la cedula";
        }

        facturaActual = new Factura(cliente);

        return "OK";
    }

    // ------------------------
    // AGREGAR PRODUCTO A FACTURA ACTUAL
    // ------------------------
    public String agregarProducto(int codigoProducto, int cantidad) {

        if (facturaActual == null) {
            return "Debe iniciar la factura antes de agregar productos";
        }

        if (cantidad < 1) {
            return "No se pudo agregar el producto";
        }

        Producto producto = buscarProductoPorCodigo(codigoProducto);

        if (producto == null) {
            return "No se pudo agregar el producto";
        }

        if (producto.getStock() < cantidad) {
            return "No se pudo agregar el producto";
        }

        facturaActual.agregarProducto(producto, cantidad);

        return "OK";
    }

    private Producto buscarProductoPorCodigo(int codigoProducto) {
        for (Producto producto : ServicioStock.getInstancia().obtenerProductos()) {
            if (producto.getCodigo() == codigoProducto) {
                return producto;
            }
        }

        return null;
    }

    // ------------------------
    // CONFIRMAR FACTURA
    // ------------------------
    public String confirmarFactura() {

        if (facturaActual == null) {
            return "Debe iniciar la factura antes de confirmarla";
        }

        if (!facturaActual.tieneProductos()) {
            return "No se pudo confirmar la factura, verifique si hay productos";
        }

        for (int i = 0; i < facturaActual.getLineas().size(); i++) {
            Producto producto = facturaActual.getLineas().get(i).getProducto();
            int cantidad = facturaActual.getLineas().get(i).getCantidad();

            producto.setStock(producto.getStock() - cantidad);
        }

        facturaActual.setNumero(proximoNumero);
        proximoNumero++;

        facturas.add(facturaActual);

        int numero = facturaActual.getNumero();

        facturaActual = null;

        return "Se guardo correctamente con numero " + numero;
    }

    // ------------------------
    // DESCARTAR FACTURA
    // ------------------------
    public String descartarFactura() {

        if (facturaActual == null) {
            return "No se ha iniciado la factura";
        }

        facturaActual = null;

        return "Factura descartada";
    }

    // ------------------------
    // CONSULTAS EJERCICIOS ANTERIORES
    // ------------------------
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

    // ------------------------
    // EJERCICIO 4
    // ------------------------
    public ArrayList<Cliente> clientesQueCompraronProducto(Producto producto) {
        ArrayList<Cliente> resultado = new ArrayList<>();

        for (Factura factura : facturas) {
            Cliente cliente = factura.getCliente();

            if (factura.tieneProducto(producto) && !resultado.contains(cliente)) {
                resultado.add(cliente);
            }
        }

        return resultado;
    }

    public Factura ultimaFacturaDeClienteConProducto(Cliente cliente, Producto producto) {
        Factura ultima = null;

        for (Factura factura : facturas) {
            if (factura.getCliente() == cliente && factura.tieneProducto(producto)) {
                if (ultima == null || factura.getFecha().isAfter(ultima.getFecha())) {
                    ultima = factura;
                }
            }
        }

        return ultima;
    }
}