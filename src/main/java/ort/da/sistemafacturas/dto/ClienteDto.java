package ort.da.sistemafacturas.dto;

import java.util.List;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Cliente;

@Getter
public class ClienteDto {

    private String nombre;
    private String cedula;
    private String email;

    public ClienteDto(Cliente cliente) {
        this.nombre = cliente.getNombre();
        this.cedula = cliente.getCedula();
        this.email = cliente.getEmail();
    }

    public static List<ClienteDto> fromList(List<Cliente> clientes) {
        return clientes.stream()
                .map(ClienteDto::new)
                .toList();
    }
}
