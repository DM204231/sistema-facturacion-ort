package ort.da.sistemafacturas.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;

import lombok.Getter;

public class Factura {

    @Getter
    private int numero;

    @Getter
    private Cliente cliente;

    @Getter
    private LocalDateTime fecha;

    private ArrayList<LineaFactura> lineas;

    public Factura(Cliente cliente) {
        this.cliente = cliente;
        this.fecha = LocalDateTime.now();
        this.lineas = new ArrayList<>();
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public ArrayList<LineaFactura> getLineas() {
        return lineas;
    }

    // ------------------------
    // AGREGAR PRODUCTO
    // ------------------------
    public void agregarProducto(Producto producto, int cantidad) {

        for (LineaFactura l : lineas) {
            if (l.getProducto() == producto) {
                l.agregarCantidad(cantidad);
                return;
            }
        }

        lineas.add(new LineaFactura(producto, cantidad));
    }

    // ------------------------
    // TOTAL FACTURA
    // ------------------------
    public float total() {
        float total = 0;

        for (LineaFactura l : lineas) {
            total += l.total();
        }

        return total;
    }

    public boolean tieneProductos() {
        return !lineas.isEmpty();
    }

    @Override
    public String toString() {
        return "Factura{" +
                "numero=" + numero +
                ", cliente=" + cliente +
                ", fecha=" + fecha +
                ", total=" + total() +
                '}';
    }

    public void agregar(int cantidad, Producto producto) {
    agregarProducto(producto, cantidad);
}

public boolean tieneProducto(Producto producto) {
    for (LineaFactura linea : lineas) {
        if (linea.getProducto() == producto) {
            return true;
        }
    }
    return false;
}

public float totalGastoEn(Producto producto) {
    float total = 0;

    for (LineaFactura linea : lineas) {
        if (linea.getProducto() == producto) {
            total += linea.total();
        }
    }

    return total;
}
}