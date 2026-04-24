package ort.da.sistemafacturas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RespuestaFacturaDto {

    private String mensaje;
    private boolean exito;
    private float totalFacturado;
    private FacturaActualDto facturaActual;
}