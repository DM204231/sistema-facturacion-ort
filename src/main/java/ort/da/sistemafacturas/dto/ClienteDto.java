package ort.da.sistemafacturas.dto;

import java.util.List;
import lombok.Getter;
import ort.da.sistemafacturas.modelo.Cliente;

public class ClienteDto {

    @Getter
    private String nombre;

    public ClienteDto(Cliente cliente) {
        this.nombre = cliente.getNombre();
    }

    public static List<ClienteDto> fromList(List<Cliente> clientes) {
        return clientes.stream()
                .map(ClienteDto::new)
                .toList();
    }
}
