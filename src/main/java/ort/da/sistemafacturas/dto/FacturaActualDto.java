package ort.da.sistemafacturas.dto;

import java.time.format.DateTimeFormatter;
import java.util.List;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.Factura;

@Getter
public class FacturaActualDto {

    private String nombreCliente;
    private String fecha;
    private float total;
    private List<LineaFacturaDto> lineas;

    public FacturaActualDto(Factura factura) {
        this.nombreCliente = factura.getCliente().getNombre();
        this.fecha = factura.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        this.total = factura.total();
        this.lineas = LineaFacturaDto.fromList(factura.getLineas());
    }
}