// URL base del backend
const API = 'http://localhost:8081';

// Obtiene los datos del usuario guardados al hacer login
const token    = localStorage.getItem('token');
const username = localStorage.getItem('username');
const rol      = localStorage.getItem('rol');

// Si no hay token, redirige al login
if (!token) window.location.href = 'index.html';

// Muestra el nombre y rol del usuario en el header
document.getElementById('userInfo').textContent = `${username} (${rol})`;

// Arma los headers con el token JWT para cada petición al backend
function authHeaders() {
    return {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
    };
}

// Cierra sesión: borra el token y redirige al login
function logout() {
    localStorage.clear();
    window.location.href = 'index.html';
}

// Muestra la sección seleccionada y oculta las demás
function showSection(name) {
    document.querySelectorAll('.section').forEach(s => {
        s.classList.add('hidden');
        s.classList.remove('active');
    });
    document.querySelectorAll('.nav-btn').forEach(b => b.classList.remove('active'));
    document.getElementById(`section-${name}`).classList.remove('hidden');
    document.getElementById(`section-${name}`).classList.add('active');
    document.querySelectorAll('.nav-btn').forEach(b => {
        if (b.getAttribute('onclick')?.includes(name)) b.classList.add('active');
    });
}

// Muestra un mensaje de éxito o error y lo oculta después de 4 segundos
function mostrarMsg(id, tipo, texto) {
    const el = document.getElementById(id);
    el.className = `mensaje ${tipo}`;
    el.textContent = texto;
    setTimeout(() => { el.className = 'mensaje'; el.textContent = ''; }, 4000);
}

// Devuelve el badge HTML según el estado del proyecto
function getBadge(estado) {
    const map = {
        'En progreso': 'badge-progreso',
        'Completado':  'badge-completado',
        'Pausado':     'badge-pausado',
        'Cancelado':   'badge-cancelado'
    };
    return `<span class="badge ${map[estado] || ''}">${estado}</span>`;
}

// ===================== MODALES DE EDICIÓN =====================

function cerrarModalEditar(id) {
    document.getElementById(id).classList.add('hidden');
}

// Cierra modales de edición al hacer clic fuera
['modalEditarEmpleado', 'modalEditarCliente', 'modalEditarProyecto'].forEach(id => {
    document.addEventListener('click', (e) => {
        const modal = document.getElementById(id);
        if (e.target === modal) cerrarModalEditar(id);
    });
});

// --- EDITAR EMPLEADO ---
function abrirEditarEmpleado(id, nombre, cargo, email, salario) {
    document.getElementById('editEmpId').value = id;
    document.getElementById('editEmpNombre').value = nombre;
    document.getElementById('editEmpCargo').value = cargo;
    document.getElementById('editEmpEmail').value = email;
    document.getElementById('editEmpSalario').value = salario;
    document.getElementById('modalEditarEmpleado').classList.remove('hidden');
}

async function guardarEmpleado() {
    const id = document.getElementById('editEmpId').value;
    const body = {
        nombre:  document.getElementById('editEmpNombre').value.trim(),
        cargo:   document.getElementById('editEmpCargo').value.trim(),
        email:   document.getElementById('editEmpEmail').value.trim(),
        salario: parseFloat(document.getElementById('editEmpSalario').value)
    };
    try {
        const res = await fetch(`${API}/api/empleados/${id}`, {
            method: 'PUT',
            headers: authHeaders(),
            body: JSON.stringify(body)
        });
        if (!res.ok) throw new Error('Error al actualizar');
        cerrarModalEditar('modalEditarEmpleado');
        cargarEmpleados();
    } catch (e) {
        document.getElementById('msgEditEmp').textContent = '❌ ' + e.message;
    }
}

// --- EDITAR CLIENTE ---
function abrirEditarCliente(id, nombre, email, telefono, empresa) {
    document.getElementById('editCliId').value = id;
    document.getElementById('editCliNombre').value = nombre;
    document.getElementById('editCliEmail').value = email;
    document.getElementById('editCliTelefono').value = telefono;
    document.getElementById('editCliEmpresa').value = empresa;
    document.getElementById('modalEditarCliente').classList.remove('hidden');
}

async function guardarCliente() {
    const id = document.getElementById('editCliId').value;
    const body = {
        nombre:   document.getElementById('editCliNombre').value.trim(),
        email:    document.getElementById('editCliEmail').value.trim(),
        telefono: document.getElementById('editCliTelefono').value.trim(),
        empresa:  document.getElementById('editCliEmpresa').value.trim()
    };
    try {
        const res = await fetch(`${API}/api/clientes/${id}`, {
            method: 'PUT',
            headers: authHeaders(),
            body: JSON.stringify(body)
        });
        if (!res.ok) throw new Error('Error al actualizar');
        cerrarModalEditar('modalEditarCliente');
        cargarClientes();
    } catch (e) {
        document.getElementById('msgEditCli').textContent = '❌ ' + e.message;
    }
}

// --- EDITAR PROYECTO ---
function abrirEditarProyecto(id, nombre, descripcion, estado, fechaInicio, fechaFin, presupuesto) {
    document.getElementById('editPryId').value = id;
    document.getElementById('editPryNombre').value = nombre;
    document.getElementById('editPryDescripcion').value = descripcion;
    document.getElementById('editPryEstado').value = estado;
    document.getElementById('editPryFechaInicio').value = fechaInicio;
    document.getElementById('editPryFechaFin').value = fechaFin;
    document.getElementById('editPryPresupuesto').value = presupuesto;
    document.getElementById('modalEditarProyecto').classList.remove('hidden');
}

async function guardarProyecto() {
    const id = document.getElementById('editPryId').value;
    // Recuperamos el cliente_id del proyecto actual para no perderlo
    const resActual = await fetch(`${API}/api/proyectos/${id}`, { headers: authHeaders() });
    const actual = await resActual.json();
    const body = {
        nombre:      document.getElementById('editPryNombre').value.trim(),
        descripcion: document.getElementById('editPryDescripcion').value.trim(),
        estado:      document.getElementById('editPryEstado').value,
        fechaInicio: document.getElementById('editPryFechaInicio').value.trim(),
        fechaFin:    document.getElementById('editPryFechaFin').value.trim(),
        presupuesto: parseFloat(document.getElementById('editPryPresupuesto').value),
        cliente:     { id: actual.cliente.id }
    };
    try {
        const res = await fetch(`${API}/api/proyectos/${id}`, {
            method: 'PUT',
            headers: authHeaders(),
            body: JSON.stringify(body)
        });
        if (!res.ok) throw new Error('Error al actualizar');
        cerrarModalEditar('modalEditarProyecto');
        cargarProyectos();
    } catch (e) {
        document.getElementById('msgEditPry').textContent = '❌ ' + e.message;
    }
}

// ===================== MODAL DE CONFIRMACIÓN =====================

// Abre el modal y asigna la acción al botón confirmar
function abrirModal(msg, onConfirm) {
    document.getElementById('modalMsg').textContent = msg;
    document.getElementById('modalEliminar').classList.remove('hidden');
    document.getElementById('btnConfirmar').onclick = () => {
        cerrarModal();
        onConfirm();
    };
}

function cerrarModal() {
    document.getElementById('modalEliminar').classList.add('hidden');
}

// Cierra el modal si se hace clic fuera del contenido
document.getElementById('modalEliminar').addEventListener('click', (e) => {
    if (e.target === document.getElementById('modalEliminar')) cerrarModal();
});

// ===================== PROYECTOS =====================

// Carga y muestra todos los proyectos en la tabla
async function cargarProyectos() {
    try {
        const res = await fetch(`${API}/api/proyectos`, { headers: authHeaders() });
        const data = await res.json();
        const tbody = document.getElementById('tbodyProyectos');

        if (!data.length) {
            tbody.innerHTML = '<tr><td colspan="8" class="empty-state">No hay proyectos registrados.</td></tr>';
            return;
        }

        tbody.innerHTML = data.map(p => `
            <tr>
                <td>${p.id}</td>
                <td><strong>${p.nombre}</strong></td>
                <td>${getBadge(p.estado)}</td>
                <td>${p.fechaInicio}</td>
                <td>${p.fechaFin}</td>
                <td>$${p.presupuesto?.toLocaleString()}</td>
                <td>${p.cliente?.nombre || '-'}</td>
                ${rol === 'ADMIN' ? `<td>
                    <button class="btn btn-warning btn-sm" onclick="abrirEditarProyecto(${p.id}, '${p.nombre?.replace(/'/g,"\\'")}', '${p.descripcion?.replace(/'/g,"\\'")}', '${p.estado}', '${p.fechaInicio}', '${p.fechaFin}', ${p.presupuesto})">✏️</button>
                    <button class="btn btn-danger btn-sm" onclick="eliminarProyecto(${p.id}, '${p.nombre?.replace(/'/g,"\\'")}')">🗑️</button>
                </td>` : ''}
            </tr>`).join('');

        // El botón eliminar solo aparece para ADMIN
        if (rol === 'ADMIN') document.getElementById('colAccionesP').classList.remove('hidden');
    } catch (e) {
        console.error(e);
    }
}

// Crea un nuevo proyecto con los datos del formulario
async function crearProyecto() {
    const body = {
        nombre:      document.getElementById('pNombre').value.trim(),
        descripcion: document.getElementById('pDescripcion').value.trim(),
        estado:      document.getElementById('pEstado').value,
        fechaInicio: document.getElementById('pFechaInicio').value.trim(),
        fechaFin:    document.getElementById('pFechaFin').value.trim(),
        presupuesto: parseFloat(document.getElementById('pPresupuesto').value),
        cliente:     { id: parseInt(document.getElementById('pCliente').value) }
    };

    if (!body.nombre || !body.estado || !body.fechaInicio || !body.fechaFin || !body.presupuesto || !body.cliente.id) {
        mostrarMsg('msgProyecto', 'error', 'Completa todos los campos obligatorios');
        return;
    }

    try {
        // Envía POST al backend con el token en el header
        const res = await fetch(`${API}/api/proyectos`, {
            method: 'POST',
            headers: authHeaders(),
            body: JSON.stringify(body)
        });

        if (!res.ok) throw new Error('Error al crear proyecto');

        mostrarMsg('msgProyecto', 'success', '✅ Proyecto creado exitosamente');
        document.getElementById('formProyecto').classList.add('hidden');
        cargarProyectos();
    } catch (e) {
        mostrarMsg('msgProyecto', 'error', '❌ ' + e.message);
    }
}

// Elimina un proyecto por su id (solo ADMIN)
function eliminarProyecto(id, nombre) {
    abrirModal(`¿Eliminar el proyecto "${nombre}"?`, async () => {
        await fetch(`${API}/api/proyectos/${id}`, { method: 'DELETE', headers: authHeaders() });
        cargarProyectos();
    });
}

// ===================== EMPLEADOS =====================

// Carga y muestra todos los empleados en la tabla
async function cargarEmpleados() {
    try {
        const res = await fetch(`${API}/api/empleados`, { headers: authHeaders() });
        const data = await res.json();
        const tbody = document.getElementById('tbodyEmpleados');

        if (!data.length) {
            tbody.innerHTML = '<tr><td colspan="6" class="empty-state">No hay empleados registrados.</td></tr>';
            return;
        }

        tbody.innerHTML = data.map(e => `
            <tr>
                <td>${e.id}</td>
                <td><strong>${e.nombre}</strong></td>
                <td>${e.cargo}</td>
                <td>${e.email}</td>
                <td>$${e.salario?.toLocaleString()}</td>
                ${rol === 'ADMIN' ? `<td>
                    <button class="btn btn-warning btn-sm" onclick="abrirEditarEmpleado(${e.id}, '${e.nombre?.replace(/'/g,"\\'")}', '${e.cargo?.replace(/'/g,"\\'")}', '${e.email}', ${e.salario})">✏️</button>
                    <button class="btn btn-danger btn-sm" onclick="eliminarEmpleado(${e.id}, '${e.nombre?.replace(/'/g,"\\'")}')">🗑️</button>
                </td>` : ''}
            </tr>`).join('');

        if (rol === 'ADMIN') document.getElementById('colAccionesE').classList.remove('hidden');
    } catch (e) {
        console.error(e);
    }
}

// Crea un nuevo empleado con los datos del formulario
async function crearEmpleado() {
    const body = {
        nombre:  document.getElementById('eNombre').value.trim(),
        cargo:   document.getElementById('eCargo').value.trim(),
        email:   document.getElementById('eEmail').value.trim(),
        salario: parseFloat(document.getElementById('eSalario').value)
    };

    if (!body.nombre || !body.cargo || !body.email || !body.salario) {
        mostrarMsg('msgEmpleado', 'error', 'Completa todos los campos');
        return;
    }

    try {
        const res = await fetch(`${API}/api/empleados`, {
            method: 'POST',
            headers: authHeaders(),
            body: JSON.stringify(body)
        });

        if (!res.ok) throw new Error('Error al crear empleado');

        mostrarMsg('msgEmpleado', 'success', '✅ Empleado creado exitosamente');
        document.getElementById('formEmpleado').classList.add('hidden');
        cargarEmpleados();
    } catch (e) {
        mostrarMsg('msgEmpleado', 'error', '❌ ' + e.message);
    }
}

// Elimina un empleado por su id (solo ADMIN)
function eliminarEmpleado(id, nombre) {
    abrirModal(`¿Eliminar al empleado "${nombre}"?`, async () => {
        await fetch(`${API}/api/empleados/${id}`, { method: 'DELETE', headers: authHeaders() });
        cargarEmpleados();
    });
}

// ===================== CLIENTES =====================

// Carga y muestra todos los clientes en la tabla
async function cargarClientes() {
    try {
        const res = await fetch(`${API}/api/clientes`, { headers: authHeaders() });
        const data = await res.json();
        const tbody = document.getElementById('tbodyClientes');

        if (!data.length) {
            tbody.innerHTML = '<tr><td colspan="6" class="empty-state">No hay clientes registrados.</td></tr>';
            return;
        }

        tbody.innerHTML = data.map(c => `
            <tr>
                <td>${c.id}</td>
                <td><strong>${c.nombre}</strong></td>
                <td>${c.email}</td>
                <td>${c.telefono}</td>
                <td>${c.empresa}</td>
                ${rol === 'ADMIN' ? `<td>
                    <button class="btn btn-warning btn-sm" onclick="abrirEditarCliente(${c.id}, '${c.nombre?.replace(/'/g,"\\'")}', '${c.email}', '${c.telefono}', '${c.empresa?.replace(/'/g,"\\'")}')">✏️</button>
                    <button class="btn btn-danger btn-sm" onclick="eliminarCliente(${c.id}, '${c.nombre?.replace(/'/g,"\\'")}')">🗑️</button>
                </td>` : ''}
            </tr>`).join('');

        if (rol === 'ADMIN') document.getElementById('colAccionesC').classList.remove('hidden');
        return data;
    } catch (e) {
        console.error(e);
        return [];
    }
}

// Crea un nuevo cliente con los datos del formulario
async function crearCliente() {
    const body = {
        nombre:   document.getElementById('cNombre').value.trim(),
        email:    document.getElementById('cEmail').value.trim(),
        telefono: document.getElementById('cTelefono').value.trim(),
        empresa:  document.getElementById('cEmpresa').value.trim()
    };

    if (!body.nombre || !body.email || !body.telefono || !body.empresa) {
        mostrarMsg('msgCliente', 'error', 'Completa todos los campos');
        return;
    }

    try {
        const res = await fetch(`${API}/api/clientes`, {
            method: 'POST',
            headers: authHeaders(),
            body: JSON.stringify(body)
        });

        if (!res.ok) throw new Error('Error al crear cliente');

        mostrarMsg('msgCliente', 'success', '✅ Cliente creado exitosamente');
        document.getElementById('formCliente').classList.add('hidden');
        cargarClientes();
    } catch (e) {
        mostrarMsg('msgCliente', 'error', '❌ ' + e.message);
    }
}

// Elimina un cliente por su id (solo ADMIN)
function eliminarCliente(id, nombre) {
    abrirModal(`¿Eliminar al cliente "${nombre}"?`, async () => {
        await fetch(`${API}/api/clientes/${id}`, { method: 'DELETE', headers: authHeaders() });
        cargarClientes();
    });
}

// ===================== SELECT CLIENTES EN FORMULARIO PROYECTO =====================

// Carga los clientes en el select del formulario de proyecto
async function cargarSelectClientes() {
    const res = await fetch(`${API}/api/clientes`, { headers: authHeaders() });
    const data = await res.json();
    const select = document.getElementById('pCliente');
    select.innerHTML = '<option value="">-- Seleccionar cliente --</option>';
    data.forEach(c => {
        const opt = document.createElement('option');
        opt.value = c.id;
        opt.textContent = `${c.nombre} (${c.empresa})`;
        select.appendChild(opt);
    });
}

// ===================== PDF =====================

// Descarga el reporte PDF enviando el token en el header
async function descargarPDF() {
    try {
        const res = await fetch(`${API}/api/reportes/proyectos/pdf`, {
            method: 'GET',
            headers: authHeaders()
        });

        if (!res.ok) {
            alert('Error al generar el PDF. Verifica que haya proyectos registrados.');
            return;
        }

        // Convierte la respuesta a blob y fuerza la descarga en el navegador
        const blob = await res.blob();
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = 'reporte-proyectos.pdf';
        document.body.appendChild(a);
        a.click();
        a.remove();
        window.URL.revokeObjectURL(url);
    } catch (e) {
        alert('No se pudo conectar con el servidor');
    }
}

// ===================== BOTONES ABRIR FORMULARIOS =====================

document.getElementById('btnNuevoProyecto').addEventListener('click', () => {
    document.getElementById('formProyecto').classList.toggle('hidden');
    // Carga los clientes disponibles en el select
    cargarSelectClientes();
});

document.getElementById('btnNuevoEmpleado').addEventListener('click', () => {
    document.getElementById('formEmpleado').classList.toggle('hidden');
});

document.getElementById('btnNuevoCliente').addEventListener('click', () => {
    document.getElementById('formCliente').classList.toggle('hidden');
});

// ===================== INICIO =====================

// Al cargar el dashboard se obtienen todos los datos del backend
cargarProyectos();
cargarEmpleados();
cargarClientes();
