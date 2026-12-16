# Remedial de la Unidad III — Registro de Visitante

**Asignatura:** Desarrollo de Aplicaciones Móviles  
**Alumna:** Itzel Joseline Sánchez Hernández  
**Matrícula:** 250930  
**Contexto asignado:** Registro de visitante (último dígito de matrícula: 0)  
**Tecnología:** Android Studio, Kotlin y XML

## Descripción
Aplicación Android de una sola pantalla para registrar visitantes. Incluye cuatro campos, validaciones individuales, menú superior y persistencia local mediante `SharedPreferences`.

## Campos del formulario
1. Nombre: obligatorio y mínimo 3 caracteres.
2. Correo: debe contener `@` y `.`.
3. Número de gafete: número entero entre 1 y 999.
4. Motivo de visita: selección obligatoria entre Trámite y Reunión.

## Menú
- **Guardar:** valida los campos, conserva los datos y muestra un resumen.
- **Limpiar:** vacía los campos y elimina el registro almacenado.
- **Acerca de:** muestra el nombre y la matrícula de la alumna.

## Persistencia
Se utiliza `SharedPreferences` con el archivo local `datos`. Los datos se recuperan al iniciar nuevamente la aplicación.

## Requisitos
- Android Studio.
- JDK 17.
- Android SDK 35 instalado (Minimum SDK configurado en API 26).

## Cómo ejecutar
1. Abre la carpeta del proyecto desde Android Studio.
2. Espera a que termine Gradle Sync.
3. Ejecuta la aplicación en un emulador o dispositivo Android.

## Evidencias requeridas
Agrega aquí las seis capturas reales tomadas al probar la aplicación:

1. [ ] Formulario vacío: mensaje que identifica los campos faltantes.
2. [ ] Nombre con dos caracteres: mensaje de longitud mínima.
3. [ ] Correo sin arroba: mensaje de correo inválido.
4. [ ] Número fuera de rango (0 o 1500): mensaje de rango.
5. [ ] Registro correcto: resumen de los datos capturados.
6. [ ] Aplicación cerrada y abierta nuevamente: datos recuperados.

## Historial de commits
El proyecto se publicará mediante commits separados para documentar la estructura, la interfaz y la lógica de validación y almacenamiento.
