package ort.da.sistemafacturas.modelo;

import lombok.Getter;

public class LineaFactura {

    @Getter
    private Producto producto;
    @Getter
    private int cantidad;

    public LineaFactura(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "LineaFactura{" + "producto=" + producto + ", cantidad=" + cantidad + '}';
    }

    public float total() {
        return cantidad * producto.getPrecio();
    }
}
