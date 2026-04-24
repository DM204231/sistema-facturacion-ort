const nombreInput = document.getElementById("nombre");
const proveedorSelect = document.getElementById("proveedor");
const precioInput = document.getElementById("precio");
const unidadesInput = document.getElementById("unidades");
const btnValidar = document.getElementById("btnValidar");
const btnGuardar = document.getElementById("btnGuardar");
const mensajeDiv = document.getElementById("mensaje");
const tablaProductosBody = document.getElementById("tablaProductosBody");

// ----------------------
// CARGAR PRODUCTOS
// ----------------------
function cargarProductos() {
    fetch("/productos/listar", {
        method: "POST"
    })
    .then(res => res.json())
    .then(productos => actualizarTabla(productos))
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al cargar productos";
    });
}

// ----------------------
// CARGAR PROVEEDORES
// ----------------------
function cargarProveedores() {
    fetch("/productos/proveedores", {
        method: "POST"
    })
    .then(res => res.json())
    .then(proveedores => {
        proveedorSelect.innerHTML = '<option value="-1">Seleccione un proveedor</option>';

        proveedores.forEach((proveedor, index) => {
            const option = document.createElement("option");
            option.value = index;
            option.textContent = proveedor.nombre;
            proveedorSelect.appendChild(option);
        });
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al cargar proveedores";
    });
}

// ----------------------
// ACTUALIZAR TABLA
// ----------------------
function actualizarTabla(productos) {
    tablaProductosBody.innerHTML = "";

    productos.forEach(producto => {
        const fila = document.createElement("tr");

        fila.innerHTML = `
            <td>${producto.nombre}</td>
            <td>${producto.precio}</td>
            <td>${producto.unidades}</td>
            <td>${producto.proveedor.nombre}</td>
            <td>${producto.codigo}</td>
        `;

        tablaProductosBody.appendChild(fila);
    });
}

// ----------------------
// HABILITAR CAMPOS
// ----------------------
function habilitarIngresoDatos(habilitar) {
    proveedorSelect.disabled = !habilitar;
    precioInput.disabled = !habilitar;
    unidadesInput.disabled = !habilitar;
    btnGuardar.disabled = !habilitar;
}

// ----------------------
// LIMPIAR FORMULARIO
// ----------------------
function limpiarFormulario() {
    nombreInput.value = "";
    proveedorSelect.value = "-1";
    precioInput.value = "";
    unidadesInput.value = "";
}

// ----------------------
// VALIDAR NOMBRE
// ----------------------
btnValidar.addEventListener("click", () => {

    const nombre = nombreInput.value.trim();

    fetch("/productos/validarNombre?nombre=" + encodeURIComponent(nombre), {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        mensajeDiv.textContent = data.mensaje;

        habilitarIngresoDatos(data.habilitarIngresoDatos);

        if (!data.habilitarIngresoDatos && data.mensaje === "Ya existe el producto") {
            precioInput.value = data.precio;
            unidadesInput.value = data.unidades;

            seleccionarProveedorPorNombre(data.proveedor);
        } else if (data.habilitarIngresoDatos) {
            proveedorSelect.value = "-1";
            precioInput.value = "";
            unidadesInput.value = "";
        } else {
            proveedorSelect.value = "-1";
            precioInput.value = "";
            unidadesInput.value = "";
        }
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al validar nombre";
    });
});

// ----------------------
// SELECCIONAR PROVEEDOR EXISTENTE
// ----------------------
function seleccionarProveedorPorNombre(nombreProveedor) {
    for (let i = 0; i < proveedorSelect.options.length; i++) {
        if (proveedorSelect.options[i].textContent === nombreProveedor) {
            proveedorSelect.value = proveedorSelect.options[i].value;
            return;
        }
    }

    proveedorSelect.value = "-1";
}

// ----------------------
// GUARDAR PRODUCTO
// ----------------------
btnGuardar.addEventListener("click", () => {

    const nombre = nombreInput.value.trim();
    const precio = precioInput.value;
    const unidades = unidadesInput.value;
    const posProveedor = proveedorSelect.value;

    const url = `/productos/alta?nombre=${encodeURIComponent(nombre)}&precio=${encodeURIComponent(precio)}&unidades=${encodeURIComponent(unidades)}&posProveedor=${encodeURIComponent(posProveedor)}`;

    fetch(url, {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        mensajeDiv.textContent = data.mensaje;

        actualizarTabla(data.productos);

        if (data.exito) {
            limpiarFormulario();
            habilitarIngresoDatos(false);
        }
    })
    .catch(err => {
        console.error(err);
        mensajeDiv.textContent = "Error al guardar producto";
    });
});

// ----------------------
// INIT
// ----------------------
cargarProductos();
cargarProveedores();
habilitarIngresoDatos(false);