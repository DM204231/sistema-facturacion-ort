package ort.da.sistemafacturas.dto;

import java.time.format.DateTimeFormatter;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Cliente;
import ort.da.sistemafacturas.modelo.Factura;

@Getter
public class ClienteCompraDto {

    private String nombre;
    private String cedula;
    private String email;
    private String ultimaCompra;

    public ClienteCompraDto(Cliente cliente, Factura factura) {
        this.nombre = cliente.getNombre();
        this.cedula = cliente.getCedula();
        this.email = cliente.getEmail();
        this.ultimaCompra = factura.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
