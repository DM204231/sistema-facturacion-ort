package ort.da.sistemafacturas.modelo;

import lombok.Getter;
import lombok.Setter;

public class Producto {
    @Getter
    @Setter
    private String nombre;
    @Getter
    @Setter
    private int precio;
    @Getter
    @Setter
    private int stock;
    @Getter
    @Setter
    private Proveedor proveedor;

    public Producto(String nombre, int precio, int stock, Proveedor proveedor) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.proveedor = proveedor;
    }

    @Override
    public String toString() {
        return "Producto{" + "nombre=" + nombre + ", precio=" + precio + ", stock=" + stock + '}';
    }

    public void agregarAProveedor() {
        proveedor.agregar(this);
    }

}
