package ort.da.sistemafacturas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RespuestaValidarCedulaDto {

    private String mensaje;
    private boolean habilitarIngresoDatos;
    private String nombre;
    private String email;
}
