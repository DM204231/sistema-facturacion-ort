const totalFacturadoSpan = document.getElementById("totalFacturado");

const cedulaInput = document.getElementById("cedula");
const btnIniciar = document.getElementById("btnIniciar");

const nombreClienteSpan = document.getElementById("nombreCliente");
const fechaFacturaSpan = document.getElementById("fechaFactura");
const totalFacturaSpan = document.getElementById("totalFactura");

const codigoProductoInput = document.getElementById("codigoProducto");
const cantidadInput = document.getElementById("cantidad");
const btnAgregarProducto = document.getElementById("btnAgregarProducto");

const tablaLineasBody = document.getElementById("tablaLineasBody");

const btnConfirmar = document.getElementById("btnConfirmar");
const btnDescartar = document.getElementById("btnDescartar");

const mensajeDiv = document.getElementById("mensaje");

// ----------------------
// ACTUALIZAR PANTALLA
// ----------------------
function actualizarPantalla(data) {
    mensajeDiv.textContent = data.mensaje || "";

    totalFacturadoSpan.textContent = "$ " + data.totalFacturado;

    if (data.facturaActual == null) {
        nombreClienteSpan.textContent = "-";
        fechaFacturaSpan.textContent = "-";
        totalFacturaSpan.textContent = "$ 0";
        tablaLineasBody.innerHTML = "";
        return;
    }

    nombreClienteSpan.textContent = data.facturaActual.nombreCliente;
    fechaFacturaSpan.textContent = data.facturaActual.fecha;
    totalFacturaSpan.textContent = "$ " + data.facturaActual.total;

    tablaLineasBody.innerHTML = "";

    data.facturaActual.lineas.forEach(linea => {
        const fila = document.createElement("tr");

        fila.innerHTML = `
            <td>${linea.cantidad}</td>
            <td>${linea.nombreProducto}</td>
            <td>$ ${linea.totalLinea}</td>
        `;

        tablaLineasBody.appendChild(fila);
    });
}

// ----------------------
// CARGAR ESTADO INICIAL
// ----------------------
function cargarEstado() {
    fetch("/facturas/estado", {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => actualizarPantalla(data))
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al cargar estado de factura";
    });
}

// ----------------------
// INICIAR FACTURA
// ----------------------
btnIniciar.addEventListener("click", () => {
    const cedula = cedulaInput.value.trim();

    fetch("/facturas/iniciar?cedula=" + encodeURIComponent(cedula), {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => actualizarPantalla(data))
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al iniciar factura";
    });
});

// ----------------------
// AGREGAR PRODUCTO
// ----------------------
btnAgregarProducto.addEventListener("click", () => {
    const codigoProducto = codigoProductoInput.value;
    const cantidad = cantidadInput.value;

    const url = "/facturas/agregarProducto?codigoProducto=" 
        + encodeURIComponent(codigoProducto)
        + "&cantidad="
        + encodeURIComponent(cantidad);

    fetch(url, {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        actualizarPantalla(data);

        if (data.exito) {
            codigoProductoInput.value = "";
            cantidadInput.value = "";
        }
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al agregar producto";
    });
});

// ----------------------
// CONFIRMAR FACTURA
// ----------------------
btnConfirmar.addEventListener("click", () => {
    fetch("/facturas/confirmar", {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        actualizarPantalla(data);

        if (data.exito) {
            cedulaInput.value = "";
            codigoProductoInput.value = "";
            cantidadInput.value = "";
        }
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al confirmar factura";
    });
});

// ----------------------
// DESCARTAR FACTURA
// ----------------------
btnDescartar.addEventListener("click", () => {
    fetch("/facturas/descartar", {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        actualizarPantalla(data);

        if (data.exito) {
            cedulaInput.value = "";
            codigoProductoInput.value = "";
            cantidadInput.value = "";
        }
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al descartar factura";
    });
});

// ----------------------
// INIT
// ----------------------
cargarEstado();