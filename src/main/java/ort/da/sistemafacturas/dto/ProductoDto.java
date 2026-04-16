package ort.da.sistemafacturas.dto;

import lombok.Data;
import ort.da.sistemafacturas.modelo.Producto;

@Data
public class ProductoDto {

    private String nombre;
    private int precio;
    private int unidades;
    private String proveedor;

    public ProductoDto(Producto producto) {
        nombre = producto.getNombre();
        precio = producto.getPrecio();
        unidades = producto.getStock();
        proveedor = producto.getProveedor().getNombre();
    }
}
