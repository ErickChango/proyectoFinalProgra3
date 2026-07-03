// URL base del backend
const API = 'http://localhost:8081';

// Escucha el envío del formulario de login
document.getElementById('loginForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value.trim();
    const errorDiv = document.getElementById('loginError');

    try {
        // Llama al endpoint de login del backend
        const res = await fetch(`${API}/api/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });

        const data = await res.json();

        // Si el servidor responde con error, muestra el mensaje
        if (!res.ok) {
            errorDiv.textContent = data.error || 'Credenciales inválidas';
            errorDiv.classList.remove('hidden');
            return;
        }

        // Guarda el token y datos del usuario en el navegador
        localStorage.setItem('token', data.token);
        localStorage.setItem('username', data.username);
        localStorage.setItem('rol', data.rol);

        // Redirige al dashboard principal
        window.location.href = 'dashboard.html';

    } catch (err) {
        errorDiv.textContent = 'No se pudo conectar con el servidor';
        errorDiv.classList.remove('hidden');
    }
});
