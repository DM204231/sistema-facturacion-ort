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

    public void agregarCantidad(int cantidad) {
        this.cantidad += cantidad;
    }

    public float total() {
        return cantidad * producto.getPrecio();
    }

    @Override
    public String toString() {
        return "LineaFactura{" +
                "producto=" + producto +
                ", cantidad=" + cantidad +
                '}';
    }
}
