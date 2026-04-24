package ort.da.sistemafacturas.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class Cliente {

    private String nombre;
    private String cedula;
    private String email;
}