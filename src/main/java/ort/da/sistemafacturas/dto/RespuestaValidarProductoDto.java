package ort.da.sistemafacturas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RespuestaValidarProductoDto {

    private String mensaje;
    private boolean habilitarIngresoDatos;
    private String proveedor;
    private int precio;
    private int unidades;
}