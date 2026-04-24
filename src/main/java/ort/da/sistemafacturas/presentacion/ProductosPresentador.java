package ort.da.sistemafacturas.presentacion;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ort.da.sistemafacturas.dto.ProductoDto;
import ort.da.sistemafacturas.dto.ProveedorDto;
import ort.da.sistemafacturas.dto.RespuestaAltaProductoDto;
import ort.da.sistemafacturas.dto.RespuestaValidarProductoDto;
import ort.da.sistemafacturas.modelo.Producto;
import ort.da.sistemafacturas.servicios.ServicioStock;

@RestController
@RequestMapping("/productos")
public class ProductosPresentador {

    // ------------------------
    // LISTAR PRODUCTOS
    // ------------------------
    @PostMapping("/listar")
    public List<ProductoDto> listarProductos() {
        return ProductoDto.fromList(
                ServicioStock.getInstancia().obtenerProductos()
        );
    }

    // ------------------------
    // LISTAR PROVEEDORES
    // ------------------------
    @PostMapping("/proveedores")
    public List<ProveedorDto> listarProveedores() {
        return ProveedorDto.fromList(
                ServicioStock.getInstancia().obtenerProveedores()
        );
    }

    // ------------------------
    // VALIDAR NOMBRE
    // ------------------------
    @PostMapping("/validarNombre")
    public RespuestaValidarProductoDto validarNombre(@RequestParam String nombre) {

        ServicioStock servicio = ServicioStock.getInstancia();

        if (!servicio.nombreProductoValido(nombre)) {
            return new RespuestaValidarProductoDto(
                    "Nombre de producto incorrecto",
                    false,
                    "",
                    0,
                    0
            );
        }

        Producto existente = servicio.buscarProductoPorNombre(nombre);

        if (existente != null) {
            return new RespuestaValidarProductoDto(
                    "Ya existe el producto",
                    false,
                    existente.getProveedor().getNombre(),
                    existente.getPrecio(),
                    existente.getStock()
            );
        }

        return new RespuestaValidarProductoDto(
                "Nombre válido",
                true,
                "",
                0,
                0
        );
    }

    // ------------------------
    // ALTA PRODUCTO
    // ------------------------
    @PostMapping("/alta")
    public RespuestaAltaProductoDto altaProducto(
            @RequestParam String nombre,
            @RequestParam int precio,
            @RequestParam int unidades,
            @RequestParam int posProveedor) {

        ServicioStock servicio = ServicioStock.getInstancia();

        boolean exito = servicio.altaProducto(nombre, precio, unidades, posProveedor);

        if (!exito) {
            return new RespuestaAltaProductoDto(
                    "No se pudo agregar el producto",
                    false,
                    ProductoDto.fromList(servicio.obtenerProductos())
            );
        }

        return new RespuestaAltaProductoDto(
                "Producto agregado correctamente",
                true,
                ProductoDto.fromList(servicio.obtenerProductos())
        );
    }
}
