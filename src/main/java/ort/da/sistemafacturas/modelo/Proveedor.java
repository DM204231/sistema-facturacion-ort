package ort.da.sistemafacturas.modelo;

import java.util.ArrayList;

import lombok.Getter;

public class Proveedor {

    @Getter
    private String nombre;
    @Getter
    private ArrayList<Producto> productos;

    public Proveedor(String nombre) {
        productos = new ArrayList<>();
        this.nombre = nombre;
    }

    public void agregar(Producto producto) {
        productos.add(producto);
    }

    @Override
    public String toString() {
        return "Proveedor{" + "nombre=" + nombre + '}';
    }
}
