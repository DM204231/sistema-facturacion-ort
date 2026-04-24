package ort.da.sistemafacturas.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RespuestaProductoMasBaratoDto {

    private String mensaje;
    private boolean exito;
    private ProductoDto producto;
    private List<ClienteCompraDto> clientes;
}