async function login() {
const username = document.getElementById("username").value.trim();
const password = document.getElementById("password").value.trim();
const mensaje = document.getElementById("mensaje");

mensaje.textContent = "";

const res = await fetch("/api/auth/login", {
method: "POST",
headers: {"Content-Type": "application/json"},
body: JSON.stringify({username, password})
});

if (!res.ok) {
mensaje.textContent = "Usuario o contraseña incorrectos";
return;
}

const data = await res.json();
localStorage.setItem("token", data.token);
localStorage.setItem("rol", data.rol);
window.location.href = "/dashboard.html";
}
