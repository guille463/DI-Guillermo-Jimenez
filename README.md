# YouCare 

- **Alumno:** Guillermo Rafael Jiménez Muñoz
- **Módulo:** Desarrollo de Interfaces · 2.º DAM
- **Temática:** directorio de profesionales y servicios locales de cuidados
- **IDE:** NetBeans · Maven · Java 25
- **Inicio de sesión:** de momento entra con cualquier usuario

## Hito 0 

Elegí hacer YouCare, un directorio donde se registran clientes, cuidadores y empresas de cuidados. En `FICHA.md` definí los 7 campos (nombre, ubicación, edad, reseñas, provincia, modalidad y disponible), los menús, las columnas de la tabla y los mensajes de error. Dibujé cinco bocetos en `bocetos/`: inicio de sesión, ventana principal y un formulario de alta para cliente, cuidador y empresa. También dejé el proyecto Maven listo con el paquete `dam.di` y Java 25.

## Hito 1 · Inicio de sesión y layouts

Hice la ventana de inicio de sesión con usuario, contraseña y los botones Entrar y Salir, y cambié `Aplicacion` para que la app arranque por ahí. Entrar abre la ventana principal y cierra el login; Intro también entra.

Después pasé las dos ventanas a layouts. En el login usé `BorderLayout` para el título, los datos y los botones, `GridBagLayout` para colocar las etiquetas y los campos, y `FlowLayout` para los botones. La ventana principal quedó con `BorderLayout`: el nombre arriba, una zona central para la tabla y abajo Cerrar sesión y Salir.

Añadí algunos extras: una casilla para mostrar la contraseña, que Intro en el usuario salte a la contraseña, tooltips, un tamaño mínimo para la ventana y una barra de estado con «Sesión iniciada: usuario».

Me quedó pendiente que el login compruebe el usuario y la contraseña.

## Hito 2 · Menú, formulario y tabla 

**Menú y clases de datos** Puse la barra de menú con Archivo, Cliente, Empresa, Cuidador/a y Ayuda, con mnemónicos y atajos (`Ctrl+N`, `Ctrl+L`, `Ctrl+Q`…). Salir ahora pregunta antes de cerrar, tanto desde el botón como desde el menú y la X, con «Cancelar» marcado por defecto. Añadí Ayuda › Acerca de y una ventana con los atajos de teclado. Creé las clases `Cliente`, `Empresa` y `Cuidador` con sus pruebas, y una clase `Config` con los límites, las expresiones regulares y los mensajes de error.

**Formulario de alta** Hice `FormularioNuevoCliente`, un diálogo modal con los datos agrupados en paneles. Al guardar comprueba que no falten campos obligatorios, que el nombre solo tenga letras, que el DNI tenga 8 números y una letra y que haya una provincia elegida. Si algo falla, avisa y pone el cursor en ese campo. Luego hice `FormularioNuevaEmpresa` con la misma idea, validando el CIF.

**La tabla** Puse en la ventana principal la tabla de clientes, con su contador y una barra con Nuevo, Editar, Borrar y un buscador. Cada alta, edición o borrado se hace en la lista y luego refresca la tabla. Editar abre el mismo formulario ya relleno; Borrar pregunta antes, diciendo a quién se va a borrar. La tabla se ordena al pulsar las cabeceras y filtra por nombre mientras escribes. Editar y borrar funcionan bien aunque la tabla esté ordenada o filtrada.

Me quedó pendiente que Cancelar cierre el formulario sin guardar, añadir al formulario de cliente los campos de reseñas y modalidad, y enganchar Empresa › Nueva a su formulario.

