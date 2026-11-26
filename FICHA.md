# Ficha de mi aplicación · Hito 0

- **Alumno/a:** Guillermo Rafael Jimenez Muñoz
- **Temática:** Directorio de profesionales y servicios locales (valoraciones y contactos)
- **Qué gestiona:** Perfiles de usuarios o profesionales registrados, su ubicación, valoración media (reseñas), disponibilidad, categoría de servicio y datos de contacto.

## Campos

Al menos 7. Como mínimo: 2 de texto · 1 número entero · 1 número decimal · 1 opción de una lista · 1 opción entre 2 o 3 · 1 sí/no.

| # | Campo | Tipo de dato | Componente | Ejemplo de valor / opciones |
|---|-------|--------------|------------|-----------------------------|
| 1 | Nombre | `texto` | `campo de texto` | Cristian |
| 2 | Ubicación | `texto` | `campo de texto` | Granada |
| 3 | Edad / Años experiencia | `entero` | `selector numérico` | 4 |
| 4 | Reseñas (puntuación) | `decimal` | `selector numérico` | 4.5 |
| 5 | Categoría / Provincia | `lista` | `lista desplegable` | Granada, Sevilla, Málaga, Madrid |
| 6 | Modalidad de servicio | `opción` | `botones de opción` | Presencial / Online / Ambos |
| 7 | Perfil verificado / Disponible | `sí/no` | `casilla` | Marcada (Sí) / Desmarcada (No) |

Tipos de dato: `texto`, `entero`, `decimal`, `lista`, `opción`, `sí/no`.
Componentes: `campo de texto`, `selector numérico`, `lista desplegable`, `botones de opción`, `casilla`.

## Pantallas

Las fotos de tus bocetos, en la carpeta `bocetos/` con estos nombres (`.jpg` o `.png`):

| Pantalla | Foto |
|----------|------|
| Inicio de sesión | `bocetos/1_inicio_sesion.jpg` |
| Ventana principal | `bocetos/2_ventana_principal.jpg` |
| Formulario de alta | `bocetos/3_formulario.jpg` |

### Ventana principal

- **Menús y sus opciones:**
  - Archivo (File): Nuevo registro / Alta, Cerrar sesión, Salir.
  - Edición (Edit): Editar perfil seleccionado, Eliminar registro, Limpiar filtros.
- **Columnas de la tabla:** `foto_perfil`, `nombre`, `ubicacion`, `reseñas`

### Qué hace cada botón

- **Iniciar sesión (Ventana inicio de sesión):** Valida las credenciales introducidas y, si son correctas, abre la ventana principal.
- **Usuario (Ventana principal):** Muestra los datos de la sesión del usuario activo o permite cerrar sesión / volver al acceso.
- **Buscador / Filtrar (Ventana principal):** Filtra en tiempo real las filas de la tabla según el texto escrito en el campo `Buscador`.
- **Guardar (Formulario de alta):** Valida que los campos obligatorios estén rellenos y añade el nuevo perfil como una fila en la tabla de la ventana principal.
- **Cancelar / Limpiar (Formulario de alta):** Vacía los campos del formulario o cierra la ventana sin guardar cambios.

### Mensajes

- Si el usuario o la contraseña están mal: «Usuario o contraseña incorrectos. Por favor, inténtalo de nuevo.»
- Si falta un campo obligatorio en el formulario: «Por favor, rellena todos los campos obligatorios antes de guardar.»
