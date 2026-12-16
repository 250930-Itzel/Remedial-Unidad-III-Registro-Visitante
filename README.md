# Remedial de la Unidad III — Registro de Visitante

**Alumna:** Itzel Joseline Sánchez Hernández  
**Matrícula:** 250930  
**Contexto asignado:** Registro de visitante (último dígito de matrícula: 0)  
**Tecnología:** Android Studio, Kotlin y XML

## Descripción
Aplicación Android de una sola pantalla para registrar visitantes. Incluye cuatro campos, validaciones, menú superior y persistencia local mediante `SharedPreferences`.

## Campos del formulario
1. **Nombre:** obligatorio y con un mínimo de 3 caracteres.
2. **Correo electrónico:** debe contener `@` y un punto después de la arroba.
3. **Número de gafete:** número entero entre 1 y 999.
4. **Motivo de visita:** selección obligatoria entre **Proveedor** y **Entrevista**.

## Menú
- **Guardar:** valida los cuatro campos; si son correctos, guarda los datos y muestra un resumen.
- **Limpiar:** vacía los campos, oculta el resumen y elimina los datos almacenados.
- **Acerca de:** muestra el nombre de la alumna y su matrícula.

## Persistencia
Se utiliza `SharedPreferences` en el almacenamiento privado de la aplicación. Los valores se recuperan al iniciar nuevamente la app y el resumen del registro vuelve a mostrarse cuando existe un registro guardado.

## Requisitos de desarrollo
- Android Studio.
- JDK 17.
- Android SDK 35.
- Minimum SDK: API 26.
- Gradle 8.9 y Android Gradle Plugin 8.7.3.

## Cómo abrir y ejecutar
1. Descarga o clona este repositorio.
2. Abre la carpeta raíz del proyecto desde Android Studio.
3. Configura Gradle JDK en JDK 17 si Android Studio lo solicita.
4. Instala Android SDK 35 desde SDK Manager.
5. Sincroniza Gradle y ejecuta la configuración **app** en un emulador o dispositivo.

> **Nota sobre Gradle Wrapper:** el repositorio todavía no incluye el archivo binario `gradle-wrapper.jar`. Para generarlo desde una instalación de Gradle 8.9, abre una terminal en la raíz del proyecto y ejecuta `gradle wrapper --gradle-version 8.9`. Después agrega y publica los archivos `gradlew`, `gradlew.bat` y `gradle/wrapper/`.

## Pruebas que deben documentarse
Toma las capturas reales desde el emulador o dispositivo y colócalas en `evidencias/` con estos nombres:

| Captura | Prueba |
|---|---|
| `01-formulario-vacio.png` | Guardar sin llenar campos y comprobar los mensajes. |
| `02-nombre-corto.png` | Escribir un nombre de dos caracteres. |
| `03-correo-invalido.png` | Escribir un correo sin arroba o sin punto después de ella. |
| `04-gafete-fuera-rango.png` | Probar 0 y 1500 como número de gafete. |
| `05-registro-correcto.png` | Guardar un registro válido y comprobar el resumen. |
| `06-persistencia.png` | Cerrar y abrir la app y comprobar que los datos continúan. |

Las capturas no se incluyen como imágenes de ejemplo: deben corresponder a la ejecución real de la aplicación.

## Historial de cambios
El historial de Git documenta por separado la creación de la interfaz, la lógica de validación y almacenamiento, y las correcciones posteriores.
