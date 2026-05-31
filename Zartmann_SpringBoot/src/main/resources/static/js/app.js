const meseroSelect = document.getElementById("meseroId");
const alimentosLista = document.getElementById("alimentosLista");
const contadorAlimentos = document.getElementById("contadorAlimentos");
const form = document.getElementById("pedidoForm");
const mensajeError = document.getElementById("mensajeError");

const dniInput = document.getElementById("dni");
const apellidoInput = document.getElementById("apellido");

document.addEventListener("DOMContentLoaded", () => {
    cargarMeseros();
    cargarAlimentos();
});

dniInput.addEventListener("input", () => {
    dniInput.value = dniInput.value.replace(/\D/g, "");
});

apellidoInput.addEventListener("input", () => {
    apellidoInput.value = apellidoInput.value.replace(/[^A-Za-zÁÉÍÓÚáéíóúÑñ ]/g, "");
});

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    limpiarErrores();

    const alimentosIds = obtenerAlimentosSeleccionados();

    if (!validarFormulario(alimentosIds)) {
        return;
    }

    const pedido = {
        cliente: {
            dni: dniInput.value.trim(),
            apellido: apellidoInput.value.trim()
        },
        meseroId: Number(meseroSelect.value),
        alimentosIds
    };

    try {
        const respuesta = await fetch("/api/pedidos", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(pedido)
        });

        if (!respuesta.ok) {
            const error = await respuesta.json();
            mostrarErrorBackend(error);
            return;
        }

        const pedidoCreado = await respuesta.json();
        window.location.href = `/detalle-pedido.html?id=${pedidoCreado.id}`;
    } catch (error) {
        mostrarMensaje("No se pudo conectar con el servidor.");
    }
});

async function cargarMeseros() {
    const respuesta = await fetch("/api/meseros");
    const meseros = await respuesta.json();

    meseroSelect.innerHTML = '<option value="">Seleccioná un mesero</option>';

    meseros.forEach((mesero) => {
        const option = document.createElement("option");
        option.value = mesero.id;
        option.textContent = `${mesero.nombre} ${mesero.apellido} - Ingreso ${formatearHora(mesero.horaIngreso)}`;
        meseroSelect.appendChild(option);
    });
}

async function cargarAlimentos() {
    const respuesta = await fetch("/api/alimentos");
    const alimentos = await respuesta.json();

    alimentosLista.innerHTML = "";

    alimentos.forEach((alimento) => {
        const label = document.createElement("label");
        label.className = "food-option";
        label.innerHTML = `
            <input type="checkbox" value="${alimento.id}">
            <span>
                <span class="food-name">${alimento.nombre}</span>
                <span class="food-price">${formatearPrecio(alimento.precio)}</span>
            </span>
        `;

        label.querySelector("input").addEventListener("change", actualizarContador);
        alimentosLista.appendChild(label);
    });
}

function validarFormulario(alimentosIds) {
    let valido = true;
    const dni = dniInput.value.trim();
    const apellido = apellidoInput.value.trim();

    if (!/^\d+$/.test(dni)) {
        document.getElementById("dniError").textContent = "El DNI solo puede tener numeros.";
        valido = false;
    }

    if (!/^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$/.test(apellido)) {
        document.getElementById("apellidoError").textContent = "El apellido solo puede tener letras.";
        valido = false;
    }

    if (!meseroSelect.value) {
        document.getElementById("meseroError").textContent = "Seleccioná un mesero.";
        valido = false;
    }

    if (alimentosIds.length < 1) {
        document.getElementById("alimentosError").textContent = "Seleccioná al menos 1 alimento.";
        valido = false;
    }

    return valido;
}

function obtenerAlimentosSeleccionados() {
    return Array.from(alimentosLista.querySelectorAll("input:checked"))
        .map((input) => Number(input.value));
}

function actualizarContador() {
    const cantidad = obtenerAlimentosSeleccionados().length;
    contadorAlimentos.textContent = `${cantidad} seleccionados`;
}

function limpiarErrores() {
    mensajeError.hidden = true;
    document.querySelectorAll("small").forEach((small) => {
        small.textContent = "";
    });
}

function mostrarErrorBackend(error) {
    const campos = Object.entries(error)
        .map(([campo, mensaje]) => `${campo}: ${mensaje}`)
        .join(" | ");
    mostrarMensaje(campos || "No se pudo crear el pedido.");
}

function mostrarMensaje(mensaje) {
    mensajeError.textContent = mensaje;
    mensajeError.hidden = false;
}

function formatearPrecio(valor) {
    return new Intl.NumberFormat("es-AR", {
        style: "currency",
        currency: "ARS"
    }).format(valor);
}

function formatearHora(valor) {
    return valor ? valor.substring(0, 5) : "";
}
