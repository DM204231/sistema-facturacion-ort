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

    private int proximoCodigo;

    private ServicioStock() {
        productos = new ArrayList<>();
        proveedores = new ArrayList<>();
        proximoCodigo = 1;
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

    // ------------------------
    // AGREGAR
    // ------------------------

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        producto.agregarAProveedor();
    }

    public void agregarProveedor(Proveedor proveedor) {
        proveedores.add(proveedor);
    }

    // ------------------------
    // GETTERS
    // ------------------------

    public List<Producto> obtenerProductos() {
        return productos;
    }

    public List<Proveedor> obtenerProveedores() {
        return proveedores;
    }

    // ------------------------
    // VALIDACIONES
    // ------------------------

    public boolean nombreProductoValido(String nombre) {
        if (nombre == null) {
            return false;
        }

        String limpio = nombre.trim();

        if (limpio.isEmpty()) {
            return false;
        }

        return limpio.length() < 50;
    }

    public Producto buscarProductoPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre.trim())) {
                return p;
            }
        }
        return null;
    }

    public boolean existeProductoConNombre(String nombre) {
        return buscarProductoPorNombre(nombre) != null;
    }

    public boolean datosProductoValidos(int precio, int unidades, Proveedor proveedor) {
        if (precio < 1) {
            return false;
        }

        if (unidades < 1) {
            return false;
        }

        if (proveedor == null) {
            return false;
        }

        return true;
    }

    // ------------------------
    // ALTA PRODUCTO
    // ------------------------

    public boolean altaProducto(String nombre, int precio, int unidades, int posProveedor) {

        if (!nombreProductoValido(nombre)) {
            return false;
        }

        if (existeProductoConNombre(nombre)) {
            return false;
        }

        if (posProveedor < 0 || posProveedor >= proveedores.size()) {
            return false;
        }

        Proveedor proveedor = proveedores.get(posProveedor);

        if (!datosProductoValidos(precio, unidades, proveedor)) {
            return false;
        }

        Producto producto = new Producto(
                proximoCodigo,
                nombre.trim(),
                precio,
                unidades,
                proveedor
        );

        proximoCodigo++;

        agregarProducto(producto);

        return true;
    }

    // ------------------------
    // CREAR PARA DATOS DE PRUEBA
    // ------------------------

    public Producto crearProducto(String nombre, int precio, int unidades, Proveedor proveedor) {

        Producto producto = new Producto(
                proximoCodigo,
                nombre.trim(),
                precio,
                unidades,
                proveedor
        );

        proximoCodigo++;

        agregarProducto(producto);

        return producto;
    }

    // ------------------------
    // OTROS (ya existentes)
    // ------------------------

    public Producto productoMasBarato() {
        Producto masBarato = null;

        for (Producto p : productos) {
            if (masBarato == null) {
                masBarato = p;
            } else if (p.getPrecio() < masBarato.getPrecio()) {
                masBarato = p;
            }
        }

        return masBarato;
    }
}