package ort.da.sistemafacturas.dto;

import java.util.List;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Producto;

@Getter
public class ProductoDto {

    private int codigo;
    private String nombre;
    private int precio;
    private int unidades;
    private ProveedorDto proveedor;

    public ProductoDto(Producto entidad) {
        this.codigo = entidad.getCodigo();
        this.nombre = entidad.getNombre();
        this.precio = entidad.getPrecio();
        this.unidades = entidad.getStock();
        this.proveedor = new ProveedorDto(entidad.getProveedor());
    }

    public static List<ProductoDto> fromList(List<Producto> entidades) {
        return entidades.stream()
                .map(ProductoDto::new)
                .toList();
    }
}