SISTEMA ACADÉMICO JWT - JAVA 21

REQUISITOS:
- Java 21
- Maven
- MySQL o XAMPP

PASOS:
1. Crear la base de datos ejecutando database.sql.
2. Abrir el proyecto en IntelliJ IDEA.
3. Revisar application.properties.
4. Si MySQL tiene contraseña, colocarla en spring.datasource.password.
5. Ejecutar AcademicoApplication.
6. Entrar a http://localhost:8080

USUARIOS INICIALES:
ADMIN:
usuario: admin
contraseña: 123456

PROFESOR:
usuario: profesor
contraseña: 123456

ALUMNO:
usuario: alumno
contraseña: 123456

FUNCIONES:
- Login con JWT.
- Roles ADMIN, PROFESOR y ALUMNO.
- Perfil editable con imagen.
- El administrador crea, edita y elimina usuarios.
- Al eliminar usuarios, también se elimina su imagen.
- Cursos.
- Asignación de alumnos a cursos.
- Profesor registra notas y asistencias.
- Alumno ve sus notas y asistencias.
- Estadísticas con Chart.js.
