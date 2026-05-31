const detallePedido = document.getElementById("detallePedido");
const params = new URLSearchParams(window.location.search);
const pedidoId = params.get("id");

document.addEventListener("DOMContentLoaded", cargarDetalle);

async function cargarDetalle() {
    if (!pedidoId) {
        detallePedido.innerHTML = '<p class="loading-text">No se encontró el pedido.</p>';
        return;
    }

    try {
        const respuesta = await fetch(`/api/pedidos/${pedidoId}`);

        if (!respuesta.ok) {
            detallePedido.innerHTML = '<p class="loading-text">No se pudo cargar el pedido.</p>';
            return;
        }

        const pedido = await respuesta.json();
        renderizarPedido(pedido);
    } catch (error) {
        detallePedido.innerHTML = '<p class="loading-text">No se pudo conectar con el servidor.</p>';
    }
}

function renderizarPedido(pedido) {
    detallePedido.innerHTML = `
        <article class="detail-card">
            <h2>Pedido</h2>
            <div class="data-row">
                <span>Fecha</span>
                <span>${formatearFecha(pedido.fechaPedido)}</span>
            </div>
        </article>

        <article class="detail-card total-card">
            <h2>Total</h2>
            <div class="data-row">
                <span>Precio total</span>
                <span>${formatearPrecio(pedido.precioTotal)}</span>
            </div>
        </article>

        <article class="detail-card">
            <h2>Mesero</h2>
            <div class="data-row">
                <span>Nombre</span>
                <span>${pedido.mesero.nombre}</span>
            </div>
            <div class="data-row">
                <span>Apellido</span>
                <span>${pedido.mesero.apellido}</span>
            </div>
            <div class="data-row">
                <span>Salario</span>
                <span>${formatearPrecio(pedido.mesero.salario)}</span>
            </div>
            <div class="data-row">
                <span>Hora de ingreso</span>
                <span>${formatearHora(pedido.mesero.horaIngreso)}</span>
            </div>
        </article>

        <article class="detail-card">
            <h2>Cliente</h2>
            <div class="data-row">
                <span>DNI</span>
                <span>${pedido.cliente.dni}</span>
            </div>
            <div class="data-row">
                <span>Apellido</span>
                <span>${pedido.cliente.apellido}</span>
            </div>
        </article>

        <article class="detail-card full">
            <h2>Alimentos solicitados</h2>
            <div class="food-tags">
                ${pedido.alimentos.map((alimento) => `<span>${alimento}</span>`).join("")}
            </div>
        </article>
    `;
}

function formatearPrecio(valor) {
    return new Intl.NumberFormat("es-AR", {
        style: "currency",
        currency: "ARS"
    }).format(valor);
}

function formatearFecha(valor) {
    const [anio, mes, dia] = valor.split("-");
    return `${dia}/${mes}/${anio}`;
}

function formatearHora(valor) {
    return valor ? valor.substring(0, 5) : "";
}
