const btnConsultar = document.getElementById("btnConsultar");

const codigoSpan = document.getElementById("codigo");
const nombreSpan = document.getElementById("nombre");
const precioSpan = document.getElementById("precio");
const stockSpan = document.getElementById("stock");

const tablaClientes = document.getElementById("tablaClientes");
const mensajeDiv = document.getElementById("mensaje");

btnConsultar.addEventListener("click", () => {

    fetch("/facturas/clientesProductoMasBarato", {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {

        mensajeDiv.textContent = data.mensaje || "";

        // limpiar tabla
        tablaClientes.innerHTML = "";

        if (!data.exito) {
            return;
        }

        // producto
        codigoSpan.textContent = data.producto.codigo;
        nombreSpan.textContent = data.producto.nombre;
        precioSpan.textContent = "$ " + data.producto.precio;
        stockSpan.textContent = data.producto.unidades;

        // clientes
        data.clientes.forEach(c => {

            const fila = document.createElement("tr");

            fila.innerHTML = `
                <td>${c.nombre}</td>
                <td>${c.cedula}</td>
                <td>${c.email}</td>
                <td>${c.ultimaCompra}</td>
            `;

            tablaClientes.appendChild(fila);
        });
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al consultar";
    });
});