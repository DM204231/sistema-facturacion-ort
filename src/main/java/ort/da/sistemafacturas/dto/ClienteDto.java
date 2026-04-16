package ort.da.sistemafacturas.dto;

import java.util.List;
import lombok.Data;
import ort.da.sistemafacturas.modelo.Cliente;

@Data
public class ClienteDto {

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
