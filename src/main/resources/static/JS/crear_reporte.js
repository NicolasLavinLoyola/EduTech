document.addEventListener('DOMContentLoaded', () => {
    const asuntoInput = document.querySelector('input[placeholder="Asunto"]');
    const descripcionTextarea = document.getElementById('descripcion');
    const crearButton = document.querySelector('.btn-primary.anc');

    crearButton.addEventListener('click', async () => {
        const reporteData = {
            asunto: asuntoInput.value,
            descripcion: descripcionTextarea.value,
            creador: localStorage.getItem('nombreUsuario') || 'usuario',
        };

        try {
            const response = await fetch('/api/v1/reportes', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(reporteData)
            });

            if (response.ok) {
                const savedReporte = await response.json();
                alert('¡Reporte creado exitosamente!');
                // Limpiar los campos
                asuntoInput.value = '';
                descripcionTextarea.value = '';
                console.log('Reporte guardado:', savedReporte);
            } else {
                const errorData = await response.json();
                alert(`Error al crear el reporte: ${errorData.message || response.statusText}`);
                console.error('Error al crear el reporte:', errorData);
            }
        } catch (error) {
            console.error('Error en la red:', error);
            alert('Error de conexión. Inténtelo de nuevo más tarde.');
        }
    });
});