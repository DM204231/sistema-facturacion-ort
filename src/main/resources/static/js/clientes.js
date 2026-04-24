const cedulaInput = document.getElementById("cedula");
const nombreInput = document.getElementById("nombre");
const emailInput = document.getElementById("email");
const btnValidar = document.getElementById("btnValidar");
const btnGuardar = document.getElementById("btnGuardar");
const mensajeDiv = document.getElementById("mensaje");
const tablaClientesBody = document.getElementById("tablaClientesBody");

// ----------------------
// CARGAR CLIENTES
// ----------------------
function cargarClientes() {
    fetch("/clientes/listar", {
        method: "POST"
    })
    .then(res => res.json())
    .then(clientes => actualizarTabla(clientes))
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al cargar clientes";
    });
}

// ----------------------
// ACTUALIZAR TABLA
// ----------------------
function actualizarTabla(clientes) {
    tablaClientesBody.innerHTML = "";

    clientes.forEach(cliente => {
        const fila = document.createElement("tr");

        fila.innerHTML = `
            <td>${cliente.nombre}</td>
            <td>${cliente.cedula}</td>
            <td>${cliente.email}</td>
        `;

        tablaClientesBody.appendChild(fila);
    });
}

// ----------------------
// HABILITAR CAMPOS
// ----------------------
function habilitarIngresoDatos(habilitar) {
    nombreInput.disabled = !habilitar;
    emailInput.disabled = !habilitar;
    btnGuardar.disabled = !habilitar;
}

// ----------------------
// LIMPIAR FORM
// ----------------------
function limpiarFormulario() {
    cedulaInput.value = "";
    nombreInput.value = "";
    emailInput.value = "";
}

// ----------------------
// VALIDAR CÉDULA
// ----------------------
btnValidar.addEventListener("click", () => {

    const cedula = cedulaInput.value.trim();

    fetch("/clientes/validarCedula?cedula=" + encodeURIComponent(cedula), {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        mensajeDiv.textContent = data.mensaje;

        habilitarIngresoDatos(data.habilitarIngresoDatos);

        nombreInput.value = data.nombre || "";
        emailInput.value = data.email || "";
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al validar cédula";
    });
});

// ----------------------
// GUARDAR CLIENTE
// ----------------------
btnGuardar.addEventListener("click", () => {

    const cedula = cedulaInput.value.trim();
    const nombre = nombreInput.value.trim();
    const email = emailInput.value.trim();

    const url = `/clientes/alta?cedula=${encodeURIComponent(cedula)}&nombre=${encodeURIComponent(nombre)}&email=${encodeURIComponent(email)}`;

    fetch(url, {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        mensajeDiv.textContent = data.mensaje;

        actualizarTabla(data.clientes);

        if (data.exito) {
            limpiarFormulario();
            habilitarIngresoDatos(false);
        }
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al guardar cliente";
    });
});

// ----------------------
// INIT
// ----------------------
cargarClientes();
habilitarIngresoDatos(false);