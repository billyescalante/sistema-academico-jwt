const token = localStorage.getItem("token");
let usuarioActual = null;
let usuarios = [];
let cursos = [];
let matriculas = [];
let graficoPromedios = null;
let graficoAprobados = null;

if (!token) {
window.location.href = "/";
}

function headers() {
return {"Authorization": "Bearer " + token};
}

function img(url, size) {
return url || `https://placehold.co/${size}x${size}?text=User`;
}

async function iniciar() {
await cargarPerfil();
configurarMenuPorRol();
await cargarTodo();
mostrarSeccion("perfil");
}

async function cargarTodo() {
if (usuarioActual.rol === "ROLE_ADMIN") {
await cargarUsuarios();
await cargarCursos();
await cargarMatriculas();
await llenarSelects();
}
if (usuarioActual.rol === "ROLE_PROFESOR") {
await cargarProfesor();
}
if (usuarioActual.rol === "ROLE_ALUMNO") {
await cargarAlumno();
}
await cargarEstadisticas();
}

async function cargarPerfil() {
const res = await fetch("/api/auth/me", {headers: headers()});

if (!res.ok) {
cerrarSesion();
return;
}

usuarioActual = await res.json();

document.getElementById("perfilNombre").value = usuarioActual.nombre || "";
document.getElementById("perfilUsername").value = usuarioActual.username || "";
document.getElementById("perfilDireccion").value = usuarioActual.direccion || "";
document.getElementById("perfilTelefono").value = usuarioActual.telefono || "";
document.getElementById("perfilFoto").src = img(usuarioActual.fotoUrl, 140);

document.getElementById("perfilFotoMini").src = img(usuarioActual.fotoUrl, 90);
document.getElementById("perfilNombreMini").textContent = usuarioActual.nombre || "Usuario";
document.getElementById("perfilRolMini").textContent = nombreRol(usuarioActual.rol);
}

function configurarMenuPorRol() {
document.querySelectorAll(".admin-only").forEach(e => e.style.display = usuarioActual.rol === "ROLE_ADMIN" ? "block" : "none");
document.querySelectorAll(".profesor-only").forEach(e => e.style.display = usuarioActual.rol === "ROLE_PROFESOR" ? "block" : "none");
document.querySelectorAll(".alumno-only").forEach(e => e.style.display = usuarioActual.rol === "ROLE_ALUMNO" ? "block" : "none");
}

function nombreRol(rol) {
if (rol === "ROLE_ADMIN") return "Administrador";
if (rol === "ROLE_PROFESOR") return "Profesor";
return "Alumno";
}

function mostrarSeccion(id) {
document.querySelectorAll(".section").forEach(s => s.classList.add("d-none"));
document.getElementById(id).classList.remove("d-none");
document.querySelectorAll(".menu-btn").forEach(b => b.classList.remove("active"));
}

async function guardarPerfil() {
const formData = new FormData();
formData.append("nombre", document.getElementById("perfilNombre").value);
formData.append("direccion", document.getElementById("perfilDireccion").value);
formData.append("telefono", document.getElementById("perfilTelefono").value);

const archivo = document.getElementById("perfilArchivo").files[0];
if (archivo) formData.append("foto", archivo);

const res = await fetch("/api/usuarios/perfil", {
method: "PUT",
headers: headers(),
body: formData
});

if (res.ok) {
await cargarPerfil();
alert("Perfil actualizado");
}
}

async function cargarUsuarios() {
const res = await fetch("/api/usuarios", {headers: headers()});
usuarios = await res.json();

const tbody = document.getElementById("tablaUsuarios");
tbody.innerHTML = "";

usuarios.forEach(u => {
tbody.innerHTML += `
<tr>
<td><img class="user-photo" src="${img(u.fotoUrl, 70)}"></td>
<td>${u.nombre || ""}</td>
<td>${u.username}</td>
<td><span class="badge text-bg-primary">${nombreRol(u.rol)}</span></td>
<td>${u.telefono || ""}</td>
<td>
<button class="btn btn-warning btn-sm" onclick="editarUsuario(${u.id})">Editar</button>
<button class="btn btn-danger btn-sm" onclick="eliminarUsuario(${u.id})">Eliminar</button>
</td>
</tr>`;
});
}

async function guardarUsuario() {
const id = document.getElementById("usuarioId").value;
const formData = new FormData();

formData.append("nombre", document.getElementById("usuarioNombre").value);
formData.append("username", document.getElementById("usuarioUsername").value);
formData.append("password", document.getElementById("usuarioPassword").value);
formData.append("rol", document.getElementById("usuarioRol").value);
formData.append("direccion", document.getElementById("usuarioDireccion").value);
formData.append("telefono", document.getElementById("usuarioTelefono").value);

const foto = document.getElementById("usuarioFoto").files[0];
if (foto) formData.append("foto", foto);

const res = await fetch(id ? "/api/usuarios/" + id : "/api/usuarios", {
method: id ? "PUT" : "POST",
headers: headers(),
body: formData
});

if (res.ok) {
limpiarUsuario();
await cargarUsuarios();
await llenarSelects();
} else {
alert("No se pudo guardar usuario");
}
}

function editarUsuario(id) {
const u = usuarios.find(x => x.id === id);
document.getElementById("usuarioId").value = u.id;
document.getElementById("usuarioNombre").value = u.nombre || "";
document.getElementById("usuarioUsername").value = u.username || "";
document.getElementById("usuarioPassword").value = "";
document.getElementById("usuarioRol").value = u.rol;
document.getElementById("usuarioDireccion").value = u.direccion || "";
document.getElementById("usuarioTelefono").value = u.telefono || "";
window.scrollTo({top: 0, behavior: "smooth"});
}

async function eliminarUsuario(id) {
if (!confirm("¿Eliminar usuario y su foto?")) return;
const res = await fetch("/api/usuarios/" + id, {method: "DELETE", headers: headers()});
if (res.ok) {
await cargarUsuarios();
await cargarMatriculas();
await llenarSelects();
}
}

function limpiarUsuario() {
["usuarioId","usuarioNombre","usuarioUsername","usuarioPassword","usuarioDireccion","usuarioTelefono"].forEach(id => document.getElementById(id).value = "");
document.getElementById("usuarioRol").value = "ROLE_ALUMNO";
document.getElementById("usuarioFoto").value = "";
}

async function cargarCursos() {
const res = await fetch("/api/cursos", {headers: headers()});
cursos = await res.json();

const tbody = document.getElementById("tablaCursos");
tbody.innerHTML = "";

cursos.forEach(c => {
tbody.innerHTML += `
<tr>
<td>${c.nombre}</td>
<td>${c.descripcion || ""}</td>
<td>${c.profesorNombre || ""}</td>
<td>
<button class="btn btn-warning btn-sm" onclick="editarCurso(${c.id})">Editar</button>
<button class="btn btn-danger btn-sm" onclick="eliminarCurso(${c.id})">Eliminar</button>
</td>
</tr>`;
});
}

async function guardarCurso() {
const id = document.getElementById("cursoId").value;
const formData = new FormData();
formData.append("nombre", document.getElementById("cursoNombre").value);
formData.append("descripcion", document.getElementById("cursoDescripcion").value);
formData.append("profesorId", document.getElementById("cursoProfesor").value);

const res = await fetch(id ? "/api/cursos/" + id : "/api/cursos", {
method: id ? "PUT" : "POST",
headers: headers(),
body: formData
});

if (res.ok) {
limpiarCurso();
await cargarCursos();
await llenarSelects();
}
}

function editarCurso(id) {
const c = cursos.find(x => x.id === id);
document.getElementById("cursoId").value = c.id;
document.getElementById("cursoNombre").value = c.nombre || "";
document.getElementById("cursoDescripcion").value = c.descripcion || "";
document.getElementById("cursoProfesor").value = c.profesorId || "";
}

async function eliminarCurso(id) {
if (!confirm("¿Eliminar curso?")) return;
const res = await fetch("/api/cursos/" + id, {method: "DELETE", headers: headers()});
if (res.ok) {
await cargarCursos();
await cargarMatriculas();
await llenarSelects();
}
}

function limpiarCurso() {
document.getElementById("cursoId").value = "";
document.getElementById("cursoNombre").value = "";
document.getElementById("cursoDescripcion").value = "";
}

async function llenarSelects() {
const profesores = usuarios.filter(u => u.rol === "ROLE_PROFESOR");
const alumnos = usuarios.filter(u => u.rol === "ROLE_ALUMNO");

document.getElementById("cursoProfesor").innerHTML = profesores.map(p => `<option value="${p.id}">${p.nombre}</option>`).join("");
document.getElementById("matriculaAlumno").innerHTML = alumnos.map(a => `<option value="${a.id}">${a.nombre}</option>`).join("");
document.getElementById("matriculaCurso").innerHTML = cursos.map(c => `<option value="${c.id}">${c.nombre}</option>`).join("");
}

async function cargarMatriculas() {
const res = await fetch("/api/matriculas", {headers: headers()});
matriculas = await res.json();

const tbody = document.getElementById("tablaMatriculas");
tbody.innerHTML = "";

matriculas.forEach(m => {
tbody.innerHTML += `
<tr>
<td>${m.alumnoNombre}</td>
<td>${m.cursoNombre}</td>
<td>${m.profesorNombre}</td>
<td>${n(m.promedio)}</td>
<td>${m.asistencias || 0}</td>
<td><button class="btn btn-danger btn-sm" onclick="eliminarMatricula(${m.id})">Eliminar</button></td>
</tr>`;
});
}

async function crearMatricula() {
const formData = new FormData();
formData.append("alumnoId", document.getElementById("matriculaAlumno").value);
formData.append("cursoId", document.getElementById("matriculaCurso").value);

const res = await fetch("/api/matriculas", {method: "POST", headers: headers(), body: formData});
if (res.ok) await cargarMatriculas();
}

async function eliminarMatricula(id) {
const res = await fetch("/api/matriculas/" + id, {method: "DELETE", headers: headers()});
if (res.ok) await cargarMatriculas();
}

async function cargarProfesor() {
const res = await fetch("/api/matriculas/profesor", {headers: headers()});
const data = await res.json();

const tbody = document.getElementById("tablaProfesor");
tbody.innerHTML = "";

data.forEach(m => {
tbody.innerHTML += `
<tr>
<td>${m.alumnoNombre}</td>
<td>${m.cursoNombre}</td>
<td>
<input class="nota-input" id="n1-${m.id}" value="${m.nota1 || 0}">
<input class="nota-input" id="n2-${m.id}" value="${m.nota2 || 0}">
<input class="nota-input" id="n3-${m.id}" value="${m.nota3 || 0}">
</td>
<td>${n(m.promedio)}</td>
<td>
<input class="asis-input" id="a-${m.id}" value="${m.asistencias || 0}">
<input class="asis-input" id="f-${m.id}" value="${m.faltas || 0}">
</td>
<td>
<button class="btn btn-primary btn-sm" onclick="guardarNotas(${m.id})">Notas</button>
<button class="btn btn-success btn-sm" onclick="guardarAsistencia(${m.id})">Asistencia</button>
</td>
</tr>`;
});
}

async function guardarNotas(id) {
const formData = new FormData();
formData.append("nota1", document.getElementById("n1-" + id).value);
formData.append("nota2", document.getElementById("n2-" + id).value);
formData.append("nota3", document.getElementById("n3-" + id).value);

const res = await fetch("/api/matriculas/" + id + "/notas", {method: "PUT", headers: headers(), body: formData});
if (res.ok) await cargarProfesor();
}

async function guardarAsistencia(id) {
const formData = new FormData();
formData.append("asistencias", document.getElementById("a-" + id).value);
formData.append("faltas", document.getElementById("f-" + id).value);

const res = await fetch("/api/matriculas/" + id + "/asistencia", {method: "PUT", headers: headers(), body: formData});
if (res.ok) await cargarProfesor();
}

async function cargarAlumno() {
const res = await fetch("/api/matriculas/alumno", {headers: headers()});
const data = await res.json();

const tbody = document.getElementById("tablaAlumno");
tbody.innerHTML = "";

data.forEach(m => {
tbody.innerHTML += `
<tr>
<td>${m.cursoNombre}</td>
<td>${m.profesorNombre}</td>
<td>${n(m.nota1)} / ${n(m.nota2)} / ${n(m.nota3)}</td>
<td><span class="badge ${m.promedio >= 11 ? "text-bg-success" : "text-bg-danger"}">${n(m.promedio)}</span></td>
<td>${m.asistencias || 0}</td>
<td>${m.faltas || 0}</td>
</tr>`;
});
}

async function cargarEstadisticas() {
const res = await fetch("/api/estadisticas", {headers: headers()});
const data = await res.json();

document.getElementById("statAlumnos").textContent = data.totalAlumnos;
document.getElementById("statProfesores").textContent = data.totalProfesores;
document.getElementById("statCursos").textContent = data.totalCursos;
document.getElementById("statMatriculas").textContent = data.totalMatriculas;

if (graficoPromedios) graficoPromedios.destroy();
if (graficoAprobados) graficoAprobados.destroy();

graficoPromedios = new Chart(document.getElementById("graficoPromedios"), {
type: "bar",
data: {
labels: data.alumnos,
datasets: [{label: "Promedio", data: data.promedios}]
}
});

graficoAprobados = new Chart(document.getElementById("graficoAprobados"), {
type: "doughnut",
data: {
labels: ["Aprobados", "Desaprobados"],
datasets: [{data: [data.aprobados, data.desaprobados]}]
}
});
}

function n(v) {
return Number(v || 0).toFixed(2);
}

function cerrarSesion() {
localStorage.clear();
window.location.href = "/";
}

iniciar();
