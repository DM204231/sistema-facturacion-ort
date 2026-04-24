package ort.da.sistemafacturas.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RespuestaAltaClienteDto {

    private String mensaje;
    private boolean exito;
    private List<ClienteDto> clientes;
}
