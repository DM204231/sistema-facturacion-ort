package ort.da.sistemafacturas.dto;

import java.util.List;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Proveedor;

public class ProveedorDto {

    @Getter
    private String nombre;
    @Getter
    private int cantidadProductos;

    public ProveedorDto(Proveedor entidad) {
        this.nombre = entidad.getNombre();
        this.cantidadProductos = entidad.getProductos().size();
    }

    public static List<ProveedorDto> fromList(List<Proveedor> entidades) {
        return entidades.stream()
                .map(ProveedorDto::new)
                .toList();
    }
}
