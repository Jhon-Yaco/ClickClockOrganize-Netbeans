document.addEventListener('DOMContentLoaded', () => {

    const formNuevaAlarma = document.getElementById('form-nueva-alarma');
    const contenedorAlarmas = document.getElementById('contenedor-alarmas');

    if (!formNuevaAlarma || !contenedorAlarmas) {
        return; // Si no es la página de alarmas, el script no hace nada.
    }

    // --- FUNCIÓN PARA CARGAR Y DIBUJAR LAS ALARMAS ---
    function cargarAlarmas() {
        fetch('/ClickClockOrganize/AlarmaServlet')
            .then(response => {
                if (!response.ok) throw new Error('HTTP ' + response.status);
                return response.json();
            })
            .then(alarmas => {
                contenedorAlarmas.innerHTML = '<h2>Alarmas Guardadas</h2>';
                if (!alarmas || alarmas.length === 0) {
                    contenedorAlarmas.innerHTML += '<p>No hay alarmas guardadas.</p>';
                    return;
                }
                alarmas.forEach(alarma => {
                    const alarmaElement = document.createElement('div');
                    alarmaElement.className = `alarma-item ${!alarma.activa ? 'pausada' : ''}`;

                    // Mostrar días tal cual vienen ("L,M,X" o "Solo una vez")
                    const diasTexto = alarma.dias && alarma.dias.trim().length > 0 ? alarma.dias : 'Solo una vez';

                    alarmaElement.innerHTML = `
                        <div class="info">
                            <p><strong>Hora:</strong> ${alarma.hora}</p>
                            <p><strong>Días:</strong> ${diasTexto}</p>
                            <p><strong>Tono:</strong> ${alarma.tono}</p>
                            <p><strong>Posponer:</strong> ${alarma.posponer} min</p>
                        </div>
                        <div class="actions">
                            <button class="btn-pausar" data-id="${alarma.id}">${alarma.activa ? 'Pausar' : 'Reanudar'}</button>
                            <button class="btn-eliminar" data-id="${alarma.id}">Eliminar</button>
                        </div>
                    `;
                    contenedorAlarmas.appendChild(alarmaElement);
                });
            })
            .catch(error => console.error('Error al cargar alarmas:', error));
    }

    // --- LÓGICA PARA ENVIAR EL FORMULARIO ---
    formNuevaAlarma.addEventListener('submit', function (event) {
        event.preventDefault();
        const diasSeleccionados = Array.from(document.querySelectorAll('input[name="dias"]:checked')).map(cb => cb.value);

        const datosAlarma = {
            hora: document.getElementById('hora-alarma').value,
            tono: document.getElementById('tono-alarma').value,
            // Enviamos "L,M,X" (sin espacios). Si no hay días, mandamos cadena vacía y el servlet/DAO lo guardan.
            dias: diasSeleccionados.join(','),
            // Aseguramos número
            posponer: parseInt(document.getElementById('posponer-minutos').value || '0', 10)
        };

        fetch('/ClickClockOrganize/AlarmaServlet', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(datosAlarma)
        })
        .then(async response => {
            const data = await response.json().catch(() => ({}));
            if (!response.ok) {
                throw new Error(data.message || ('HTTP ' + response.status));
            }
            return data;
        })
        .then(data => {
            // El servlet devuelve la alarma creada (incluye id)
            // Mostramos mensaje si viene
            if (data && data.message) alert(data.message);
            formNuevaAlarma.reset();
            cargarAlarmas();
        })
        .catch(error => {
            console.error("Error al guardar:", error);
            alert('No se pudo guardar la alarma.');
        });
    });

    // --- LÓGICA PARA LOS BOTONES PAUSAR Y ELIMINAR ---
    contenedorAlarmas.addEventListener('click', function(event) {
        const boton = event.target;
        const id = boton.dataset.id;
        if (!id) return;

        // ELIMINAR
        if (boton.classList.contains('btn-eliminar')) {
            if (!confirm('¿Estás seguro de que quieres eliminar esta alarma?')) return;

            // Usamos query param ?id= para que el servlet lo lea con getParameter("id")
            fetch(`/ClickClockOrganize/EliminarAlarmaServlet?id=${encodeURIComponent(id)}`, {
                method: 'POST' // también funcionará si luego cambias a DELETE
            })
            .then(async response => {
                const data = await response.json().catch(() => ({}));
                if (!response.ok) throw new Error(data.message || ('HTTP ' + response.status));
                return data;
            })
            .then(data => {
                if (data && data.message) alert(data.message);
                // Eliminación optimista de la vista
                const item = boton.closest('.alarma-item');
                if (item) item.remove();
                // Si prefieres recargar todo: cargarAlarmas();
            })
            .catch(error => {
                console.error('Error al eliminar:', error);
                alert('ERROR: No se pudo eliminar la alarma.');
            });
        }

        // PAUSAR/REANUDAR (lo dejamos preparado; cuando hagamos el servlet lo conectamos)
        if (boton.classList.contains('btn-pausar')) {
            // Ejemplo futuro:
            // fetch(`/ClickClockOrganize/PausarAlarmaServlet?id=${encodeURIComponent(id)}`, { method: 'POST' })
            //   .then(r => r.json()).then(data => {
            //      const estaActiva = !!data.activa;
            //      boton.textContent = estaActiva ? 'Pausar' : 'Reanudar';
            //      boton.closest('.alarma-item').classList.toggle('pausada', !estaActiva);
            //   }).catch(console.error);
            alert('La función de pausar/reanudar la conectamos en el siguiente paso.');
        }
    });

    // Carga inicial
    cargarAlarmas();
});