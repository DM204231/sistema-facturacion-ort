package ort.da.sistemafacturas.dto;

import java.util.List;
import lombok.Getter;
import ort.da.sistemafacturas.modelo.Producto;

public class ProductoDto {

    @Getter
    private String nombre;
    @Getter
    private int precio;
    @Getter
    private int unidades;
    @Getter
    private ProveedorDto proveedor;

    public ProductoDto(Producto entidad) {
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
