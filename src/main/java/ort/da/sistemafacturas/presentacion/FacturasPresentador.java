package ort.da.sistemafacturas.presentacion;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ort.da.sistemafacturas.dto.ClienteDto;
import ort.da.sistemafacturas.dto.ProductoDto;
import ort.da.sistemafacturas.modelo.Cliente;
import ort.da.sistemafacturas.modelo.Producto;
import ort.da.sistemafacturas.servicios.ServicioClientes;
import ort.da.sistemafacturas.servicios.ServicioFacturas;
import ort.da.sistemafacturas.servicios.ServicioStock;

@RestController
@RequestMapping("/facturas")

public class FacturasPresentador {

    @PostMapping("/pmb")
    public ProductoDto productoMasBarato(){
    
        Producto producto = ServicioStock.getInstancia().productoMasBarato();
        return new ProductoDto(producto);
    }

    @PostMapping("/ccp")
    public Boolean clienteComproProducto(@RequestParam int posCliente, @RequestParam int posProducto){
    
        Cliente cliente = ServicioClientes.getInstancia().getClientes().get(posCliente);
        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);
        
        System.out.println("Cliente:" + cliente.toString());
        System.out.println("Producto:" + producto.toString());
        return ServicioFacturas.getInstancia().clienteComproProducto(cliente, producto);
        
    }

    @PostMapping("/cnpbmb")
    public List<ClienteDto> clientesNoCompraronProductoMasBarato(){
    
        List<Cliente> clientes = ServicioClientes.getInstancia().clientesNoCompraronProductoMasBarato();
        return ClienteDto.fromList(clientes);
    }

    @PostMapping("/gmep")
    public Cliente clienteGastoMasEnProducto(@RequestParam int posProducto ){
        
        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);
         
        return ServicioClientes.getInstancia().clienteGastoMasEn(producto);
    }

    @PostMapping("/cgmep")
    public float clienteGastoMasEnProducto(@RequestParam int posCliente,@RequestParam int posProducto ){
        
        Cliente cliente = ServicioClientes.getInstancia().getClientes().get(posCliente);
        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);
         
        return ServicioFacturas.getInstancia().clienteGastoEn(cliente, producto);
    }

    @PostMapping("/cgmdmep")
    public  List<Cliente> clientesGastaronMasDeMontoEnProducto(@RequestParam int monto,@RequestParam int posProducto ){
        
        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);
        return ServicioClientes.getInstancia().clientesGastaronMasDeEn(monto, producto);
    }
    
}
