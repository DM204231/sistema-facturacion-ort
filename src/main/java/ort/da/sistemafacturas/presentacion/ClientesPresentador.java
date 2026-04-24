package ort.da.sistemafacturas.presentacion;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ort.da.sistemafacturas.dto.ClienteDto;
import ort.da.sistemafacturas.dto.RespuestaAltaClienteDto;
import ort.da.sistemafacturas.dto.RespuestaValidarCedulaDto;
import ort.da.sistemafacturas.modelo.Cliente;
import ort.da.sistemafacturas.servicios.ServicioClientes;

@RestController
@RequestMapping("/clientes")
public class ClientesPresentador {

    @PostMapping("/listar")
    public List<ClienteDto> listarClientes() {
        return ClienteDto.fromList(ServicioClientes.getInstancia().obtenerClientes());
    }

    @PostMapping("/validarCedula")
    public RespuestaValidarCedulaDto validarCedula(@RequestParam String cedula) {

        ServicioClientes servicio = ServicioClientes.getInstancia();

        if (!servicio.cedulaValida(cedula)) {
            return new RespuestaValidarCedulaDto(
                    "Cedula incorrecta",
                    false,
                    "",
                    ""
            );
        }

        Cliente clienteExistente = servicio.buscarPorCedula(cedula);

        if (clienteExistente != null) {
            return new RespuestaValidarCedulaDto(
                    "Ya existe el cliente",
                    false,
                    clienteExistente.getNombre(),
                    clienteExistente.getEmail()
            );
        }

        return new RespuestaValidarCedulaDto(
                "Cedula válida",
                true,
                "",
                ""
        );
    }

    @PostMapping("/alta")
    public RespuestaAltaClienteDto altaCliente(
            @RequestParam String cedula,
            @RequestParam String nombre,
            @RequestParam String email) {

        ServicioClientes servicio = ServicioClientes.getInstancia();

        boolean exito = servicio.altaCliente(cedula, nombre, email);

        if (!exito) {
            return new RespuestaAltaClienteDto(
                    "No se pudo agregar el cliente",
                    false,
                    ClienteDto.fromList(servicio.obtenerClientes())
            );
        }

        return new RespuestaAltaClienteDto(
                "Cliente agregado correctamente",
                true,
                ClienteDto.fromList(servicio.obtenerClientes())
        );
    }
}
