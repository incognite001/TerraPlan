const BASE_URL = 'http://localhost:8080'; 

let sesionLocal = {
    id: null,
    nombreCompleto: "",
    email: ""
};

function mostrarSeccion(id) {
    document.querySelectorAll('.content-section').forEach(s => s.classList.add('d-none'));
    const destino = document.getElementById(id);
    if(destino) {
        destino.classList.remove('d-none');
        window.scrollTo(0, 0);
    }
    if(id === 'mapa') setTimeout(initMapa, 200);
}

// LOGICA DE REGISTRO
document.getElementById('registroForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const nombre = document.getElementById('reg-nombre').value;
    const apellido = document.getElementById('reg-apellido').value;
    const correo = document.getElementById('reg-email').value;

    const data = {
        nombre: nombre,
        apellido: apellido,
        correo: correo,
        password: document.getElementById('reg-password').value
    };

    try {
        const res = await fetch(`${BASE_URL}/users`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)  
        });

        if(res.ok) {
            const usuarioValidado = await res.json();
            localStorage.setItem('usuarioId', usuarioValidado.id);
            sesionLocal.id = usuarioValidado.id;
            sesionLocal.nombreCompleto = `${usuarioValidado.nombre} ${usuarioValidado.apellido}`;
            sesionLocal.email = usuarioValidado.correo;
            actualizarInterfazUsuario();
            Swal.fire('¡Cuenta creada!', 'Bienvenido a TerraPlan.', 'success');
            mostrarSeccion('mapa');
        } else {
            Swal.fire('Error', 'El servidor rechazó el registro.', 'error');
        }
    } catch (err) {
        Swal.fire('Error', 'No se pudo conectar con el servidor', 'error');
        console.error("Error en registro:", err);
    }
});

// LOGICA DE LOGIN 
document.getElementById('loginForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const correoInput = document.getElementById('login-email').value;
    const passwordInput = document.getElementById('login-password').value;

    const btnLogin = document.querySelector('#loginForm button');
    const textoOriginal = btnLogin.innerHTML;
    btnLogin.innerHTML = '<span class="spinner-border spinner-border-sm"></span> Verificando...';
    btnLogin.disabled = true;

    try {
        const res = await fetch(`${BASE_URL}/users/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ 
                correo: correoInput, 
                password: passwordInput 
            })
        });

        if(res.ok) {
           const usuarioValidado = await res.json();
           localStorage.setItem('usuarioId', usuarioValidado.id);
            sesionLocal.id = usuarioValidado.id; 
            sesionLocal.nombreCompleto = `${usuarioValidado.nombre} ${usuarioValidado.apellido}`;
            sesionLocal.email = usuarioValidado.correo; 
            
            actualizarInterfazUsuario();
            Swal.fire('¡Bienvenido!', 'Tus credenciales son correctas.', 'success');
            mostrarSeccion('mapa');
        } else {
            Swal.fire('Acceso Denegado', 'El correo o la contraseña son incorrectos.', 'error');
        }
    } catch (err) {
        Swal.fire('Error', 'No hay conexión con el servidor (Spring Boot apagado).', 'error');
        console.error("Error en login:", err);
    } finally {
        btnLogin.innerHTML = textoOriginal;
        btnLogin.disabled = false;
    }
});

function actualizarInterfazUsuario() {
    document.getElementById('display-nombre-completo').innerText = sesionLocal.nombreCompleto;
    document.getElementById('display-email').innerText = sesionLocal.email;
    document.getElementById('auth-actions').innerHTML = `
        <button class="btn btn-outline-danger btn-sm" onclick="location.reload()">Cerrar Sesión</button>
    `;
}

// LÓGICA MAPA
let map = null;
let currentMarker = null;
let lat = 0, lng = 0;
let marcadorVer = null; 

async function verUbicacionEnMapa(latitud, longitud, idUbicacion) {
    mostrarSeccion('mapa');
    document.getElementById('txt-lat').innerText = latitud.toFixed(6);
    document.getElementById('txt-lng').innerText = longitud.toFixed(6);
    lat = latitud;
    lng = longitud;
    try {
        const resClima = await fetch(`${BASE_URL}/climas/ubicacion/${idUbicacion}`);
        if (resClima.ok) {
            const climaDto = await resClima.json();
            document.getElementById('txt-temp').innerText = `${climaDto.temperatura} °C`;
            document.getElementById('txt-clima').innerText = climaDto.estado;
            document.getElementById('txt-humedad').innerText = `${climaDto.humedad} %`;
            document.getElementById('txt-viento').innerText = `${climaDto.viento} m/s`;
            document.getElementById('panel-clima').style.display = 'block';
        }
    } catch (err) {
        console.error("Error al recuperar el clima guardado:", err);
    }

    setTimeout(() => {
        if (map) {
            map.setView([latitud, longitud], 16);
            if (marcadorVer) map.removeLayer(marcadorVer);
            marcadorVer = L.marker([latitud, longitud]).addTo(map)
                .bindPopup(`<b>Ubicación #${idUbicacion}</b>`)
                .openPopup();
        }
    }, 350);
}
function initMapa() {
    if (map !== null) { map.invalidateSize(); return; }
    map = L.map('contenedor-mapa').setView([-12.0464, -77.0428], 13);
    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png').addTo(map);

    map.on('click', (e) => {
        lat = e.latlng.lat;
        lng = e.latlng.lng;
        
        document.getElementById('txt-lat').innerText = lat.toFixed(6);
        document.getElementById('txt-lng').innerText = lng.toFixed(6);
        
        if (currentMarker) currentMarker.setLatLng(e.latlng);
        else currentMarker = L.marker(e.latlng).addTo(map);
        
        document.getElementById('btn-save').disabled = false;
        document.getElementById('panel-clima').style.display = 'none';
    });
}

// GUARDAR UBICACIÓN Y OBTENER CLIMA
document.getElementById('btn-save').addEventListener('click', async () => {
    if (!sesionLocal.id) {
        sesionLocal.id = localStorage.getItem('usuarioId');
    }

    if (!sesionLocal.id) {
        Swal.fire('Error', 'Debes iniciar sesión para guardar ubicaciones.', 'error');
        mostrarSeccion('login');
        return;
    }
    const btnSave = document.getElementById('btn-save');
    const textoOriginal = btnSave.innerHTML;
    btnSave.innerHTML = '<span class="spinner-border spinner-border-sm"></span> Procesando...';
    btnSave.disabled = true;

    const ubicacion = {
        latitud: lat,
        longitud: lng,
        usuario: { id: sesionLocal.id }
    };
    try {
        const resUbicacion = await fetch(`${BASE_URL}/ubicaciones/guardarpais`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(ubicacion)
        });

        if(resUbicacion.ok) {
            const ubicacionGuardada = await resUbicacion.json();
            const idGenerado = ubicacionGuardada.id;

            const resClima = await fetch(`${BASE_URL}/climas/ubicacion/${idGenerado}`, {
                method: 'GET'
            });

            if(resClima.ok) {
                const climaDto = await resClima.json();
                document.getElementById('txt-temp').innerText = `${climaDto.temperatura} °C`;
                document.getElementById('txt-clima').innerText = climaDto.estado;
                document.getElementById('txt-humedad').innerText = `${climaDto.humedad} %`;
                document.getElementById('txt-viento').innerText = `${climaDto.viento} m/s`;
                document.getElementById('panel-clima').style.display = 'block';
                Swal.fire('¡Éxito!', 'Ubicación registrada y clima sincronizado.', 'success');
            } else {
                Swal.fire('Advertencia', 'Ubicación guardada, pero falló la consulta del clima.', 'warning');
            }

        } else {
            Swal.fire('Error', 'No se pudo guardar la ubicación en la BD.', 'error');
        }
    } catch (err) {
        Swal.fire('Error de Conexión', 'No se pudo conectar con el servidor backend.', 'error');
        console.error("Error en mapa/clima:", err);
    } finally {
        btnSave.innerHTML = textoOriginal;
        btnSave.disabled = false;
    }
}); 

// FUNCIÓN PARA LISTAR (ESTA DEBE ESTAR AFUERA)
async function mostrarMisUbicaciones() {
    const idParaConsulta = sesionLocal.id || localStorage.getItem('usuarioId');

    if (!idParaConsulta) {
        Swal.fire('Inicia Sesión', 'Debes estar logueado.', 'warning');
        mostrarSeccion('login');
        return;
    }

    mostrarSeccion('lista-ubicaciones');
    const tbody = document.getElementById('tabla-ubicaciones-body');
    tbody.innerHTML = '<tr><td colspan="5" class="text-center">Cargando...</td></tr>';

    try {
        const res = await fetch(`${BASE_URL}/ubicaciones/usuario/${sesionLocal.id}`);
        if (res.ok) {
            const ubicaciones = await res.json();
            
            if (ubicaciones.length === 0) {
                tbody.innerHTML = '<tr><td colspan="5" class="text-center text-muted">Aún no tienes ubicaciones guardadas.</td></tr>';
                return;
            }

            tbody.innerHTML = ''; 
            ubicaciones.forEach(ubi => {
                tbody.innerHTML += `
                    <tr>
                        <td class="fw-bold">#${ubi.id}</td>
                        <td>${ubi.latitud.toFixed(4)}</td>
                        <td>${ubi.longitud.toFixed(4)}</td>
                        <td>${ubi.pais || 'Perú'} / ${ubi.ciudad || 'Lima'}</td>
                        <td>
                            <button class="btn btn-sm btn-success" 
                                onclick="verUbicacionEnMapa(${ubi.latitud}, ${ubi.longitud}, ${ubi.id})">
                                Ver en Mapa
                            </button>
                        </td>
                    </tr>`;
            });
        }
    } catch (err) {
        console.error("Error:", err);
    }
}