package ort.da.sistemafacturas.presentacion;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ort.da.sistemafacturas.dto.ClienteCompraDto;
import ort.da.sistemafacturas.dto.ClienteDto;
import ort.da.sistemafacturas.dto.ProductoDto;
import ort.da.sistemafacturas.dto.FacturaActualDto;
import ort.da.sistemafacturas.dto.RespuestaFacturaDto;
import ort.da.sistemafacturas.dto.RespuestaProductoMasBaratoDto;
import ort.da.sistemafacturas.modelo.Cliente;
import ort.da.sistemafacturas.modelo.Factura;
import ort.da.sistemafacturas.modelo.Producto;
import ort.da.sistemafacturas.servicios.ServicioClientes;
import ort.da.sistemafacturas.servicios.ServicioFacturas;
import ort.da.sistemafacturas.servicios.ServicioStock;




@RestController
@RequestMapping("/facturas")
public class FacturasPresentador {

    // ------------------------
    // EJERCICIOS ANTERIORES
    // ------------------------

    @PostMapping("/pmb")
    public ProductoDto productoMasBarato() {
        Producto producto = ServicioStock.getInstancia().productoMasBarato();
        return new ProductoDto(producto);
    }

    @PostMapping("/ccp")
    public Boolean clienteComproProducto(@RequestParam int posCliente, @RequestParam int posProducto) {

        Cliente cliente = ServicioClientes.getInstancia().getClientes().get(posCliente);
        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);

        return ServicioFacturas.getInstancia().clienteComproProducto(cliente, producto);
    }

    @PostMapping("/cnpbmb")
    public List<ClienteDto> clientesNoCompraronProductoMasBarato() {

        List<Cliente> clientes = ServicioClientes.getInstancia().clientesNoCompraronProductoMasBarato();
        return ClienteDto.fromList(clientes);
    }

    @PostMapping("/gmep")
    public Cliente clienteGastoMasEnProducto(@RequestParam int posProducto) {

        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);

        return ServicioClientes.getInstancia().clienteGastoMasEn(producto);
    }

    @PostMapping("/cgmep")
    public float clienteGastoMasEnProducto(@RequestParam int posCliente, @RequestParam int posProducto) {

        Cliente cliente = ServicioClientes.getInstancia().getClientes().get(posCliente);
        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);

        return ServicioFacturas.getInstancia().clienteGastoEn(cliente, producto);
    }

    @PostMapping("/cgmdmep")
    public List<Cliente> clientesGastaronMasDeMontoEnProducto(@RequestParam int monto,
            @RequestParam int posProducto) {

        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);
        return ServicioClientes.getInstancia().clientesGastaronMasDeEn(monto, producto);
    }

    // ------------------------
    // EJERCICIO 3 – FACTURAS
    // ------------------------

    @PostMapping("/estado")
    public RespuestaFacturaDto estado() {

        ServicioFacturas servicio = ServicioFacturas.getInstancia();

        return new RespuestaFacturaDto(
                "",
                true,
                servicio.totalFacturado(),
                crearFacturaActualDto(servicio.getFacturaActual()));
    }

    @PostMapping("/iniciar")
    public RespuestaFacturaDto iniciar(@RequestParam String cedula) {

        ServicioFacturas servicio = ServicioFacturas.getInstancia();

        String mensaje = servicio.iniciarFactura(cedula);
        boolean exito = mensaje.equals("OK");

        return new RespuestaFacturaDto(
                exito ? "Factura iniciada correctamente" : mensaje,
                exito,
                servicio.totalFacturado(),
                crearFacturaActualDto(servicio.getFacturaActual()));
    }

    @PostMapping("/agregarProducto")
    public RespuestaFacturaDto agregarProducto(
            @RequestParam int codigoProducto,
            @RequestParam int cantidad) {

        ServicioFacturas servicio = ServicioFacturas.getInstancia();

        String mensaje = servicio.agregarProducto(codigoProducto, cantidad);
        boolean exito = mensaje.equals("OK");

        return new RespuestaFacturaDto(
                exito ? "Producto agregado correctamente" : mensaje,
                exito,
                servicio.totalFacturado(),
                crearFacturaActualDto(servicio.getFacturaActual()));
    }

    @PostMapping("/confirmar")
    public RespuestaFacturaDto confirmar() {

        ServicioFacturas servicio = ServicioFacturas.getInstancia();

        String mensaje = servicio.confirmarFactura();
        boolean exito = mensaje.startsWith("Se guardo correctamente");

        return new RespuestaFacturaDto(
                mensaje,
                exito,
                servicio.totalFacturado(),
                crearFacturaActualDto(servicio.getFacturaActual()));
    }

    @PostMapping("/descartar")
    public RespuestaFacturaDto descartar() {

        ServicioFacturas servicio = ServicioFacturas.getInstancia();

        String mensaje = servicio.descartarFactura();
        boolean exito = mensaje.equals("Factura descartada");

        return new RespuestaFacturaDto(
                mensaje,
                exito,
                servicio.totalFacturado(),
                crearFacturaActualDto(servicio.getFacturaActual()));
    }
    @PostMapping("/clientesProductoMasBarato")
public RespuestaProductoMasBaratoDto clientesProductoMasBarato() {

    Producto producto = ServicioStock.getInstancia().productoMasBarato();

    if (producto == null) {
        return new RespuestaProductoMasBaratoDto(
                "No hay productos ingresados.",
                false,
                null,
                new java.util.ArrayList<>()
        );
    }

    List<Cliente> clientes = ServicioFacturas.getInstancia()
            .clientesQueCompraronProducto(producto);

    if (clientes.isEmpty()) {
        return new RespuestaProductoMasBaratoDto(
                "No hay clientes que hayan comprado el producto.",
                false,
                new ProductoDto(producto),
                new java.util.ArrayList<>()
        );
    }

    List<ClienteCompraDto> clientesDto = new java.util.ArrayList<>();

    for (Cliente cliente : clientes) {

        Factura ultimaFactura = ServicioFacturas.getInstancia()
                .ultimaFacturaDeClienteConProducto(cliente, producto);

        clientesDto.add(new ClienteCompraDto(cliente, ultimaFactura));
    }

    return new RespuestaProductoMasBaratoDto(
            "",
            true,
            new ProductoDto(producto),
            clientesDto
    );
}

    // ------------------------
    // HELPER
    // ------------------------

    private FacturaActualDto crearFacturaActualDto(Factura factura) {
        if (factura == null) {
            return null;
        }

        return new FacturaActualDto(factura);
    }
}