package ort.da.sistemafacturas.dto;

import java.util.List;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.LineaFactura;

@Getter
public class LineaFacturaDto {

    private int cantidad;
    private String nombreProducto;
    private float totalLinea;

    public LineaFacturaDto(LineaFactura linea) {
        this.cantidad = linea.getCantidad();
        this.nombreProducto = linea.getProducto().getNombre();
        this.totalLinea = linea.total();
    }

    public static List<LineaFacturaDto> fromList(List<LineaFactura> lineas) {
        return lineas.stream()
                .map(LineaFacturaDto::new)
                .toList();
    }
}