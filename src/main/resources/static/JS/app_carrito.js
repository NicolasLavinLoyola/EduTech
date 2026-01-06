API_URL = "/api/v1/carrito";

const carrito = (() => {
    const API = "/api/v1/carrito";

    async function listarCarrito() {
        try {
            const response = await fetch(API);
            const curso = await response.json();

            const tbody = document.querySelector("#tablaCarrito tbody");
            const TotalCurso = document.getElementById("totalCarrito");
            const totalPrecio = document.getElementById("totalPrecio");

            // Solo actualiza si los elementos existen
            if (tbody && TotalCurso && totalPrecio) {
                tbody.innerHTML = "";
                TotalCurso.textContent = curso.length;

                let sumaTotal = 0;

                curso.forEach(curso => {
                    sumaTotal += curso.precio ?? 0;
                    const fila = `
                        <tr>
                            <td>${curso.id}</td>
                            <td>${curso.nombre}</td>
                            <td>${curso.categoria}</td>
                            <td>${curso.precio}</td>
                            <td>${curso.instructor}</td> 
                            <td>${curso.fechaActualizacion}</td> 
                            <td>
                                <button onClick="carrito.eliminarCurso(${curso.id})">Eliminar</button>
                            </td>
                        </tr>
                    `;
                    tbody.innerHTML += fila;
                });

                totalPrecio.textContent = sumaTotal;
            }
        } catch (err) {
            console.error("Error al cargar el carrito: ", err);
        }
    }

    // Agregar un curso al carrito
    async function agregarCurso(id) {
        try {
            await fetch(`${API}/agregar/${id}`, { method: "POST" });

            await noti.agregarNoti("Curso agregado al carrito");
            mostrarNotificaciones();

            alert("Curso agregado al carrito");
            listarCarrito();
        } catch (err) {
            console.error("Error al agregar al carrito: " + err);
        }
    }

    // Eliminar un curso del carrito
    async function eliminarCurso(id) {
        try {
            await fetch(`${API}/eliminar/${id}`, { method: "DELETE" });
            await noti.agregarNoti("Curso eliminado del carrito");
            alert("Curso se eliminó del carro");
            listarCarrito();
        } catch (err) {
            console.error("Error al eliminar el curso del carrito", err);
        }
    }

    // Vaciar el carrito
    async function vaciarCarrito() {
        if (confirm("¿Estás seguro de vaciar el carrito?")) {
            await fetch(`${API}/vaciar`, { method: "DELETE" });
            await noti.agregarNoti("Carrito vaciado");
            alert("El carrito está vacío.");
            listarCarrito();
        }
    }

    // Confirmar compra
    async function confirmarCompra() {
        const totalPrecioElem = document.getElementById("totalPrecio");
        const total = totalPrecioElem ? totalPrecioElem.textContent : "0";

        if (parseInt(total) === 0) {
            alert("El carrito está vacío.");
            return;
        }

        if (confirm(`¿Desea confirmar tu compra por $${total}?`)) {
            await fetch(`${API}/vaciar`, { method: "DELETE" });
            await noti.agregarNoti("Compra confirmada");
            alert("¡Gracias por darme plata!");
            listarCarrito();
        }
    }

    return {
        listarCarrito,
        agregarCurso,
        eliminarCurso,
        vaciarCarrito,
        confirmarCompra
    };
})();
