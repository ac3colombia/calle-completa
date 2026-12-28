# Changelog de Calle Completa

Cambios propios de Calle Completa sobre StreetComplete. El historial del proyecto original está
en `CHANGELOG.md` y no se modifica aquí.

Cada versión se llama como la versión de StreetComplete en la que se basa, más `-cc`, el año y el
mes, y una letra que avanza con cada entrega del mes (`v65.1-cc2612g`). Dentro de la app, estas
entradas aparecen encima de las de StreetComplete: `app/src/commonMain/composeResources/files/changelog.html`
se genera con la tarea `updateChangelog` a partir de este archivo y de `CHANGELOG.md`.

## v65.1-cc2612q

Prueba 16.

### Preguntas
- El botón «↻» para repetir la última respuesta ahora está arriba del formulario, no abajo.
- Pregunta de piso (level): debajo del número sale una línea con los dos valores, el de OpenStreetMap y cómo se llama ese piso en Colombia (level=0 es piso 1, level=1 es piso 2, level=-1 es sótano 1, level=0.5 es entre piso 1 y piso 2). Lo que se guarda en OpenStreetMap no cambia.

### Mapa
- Con «Responder solo preguntas cercanas» en 30 m o 100 m, el mapa dibuja un círculo con ese alcance alrededor de tu ubicación, y las preguntas de fuera del círculo salen atenuadas. Con «Cualquier distancia» no hay círculo ni preguntas atenuadas.

### Ajustes
- La búsqueda de la lista de preguntas también encuentra por la clave o el valor de OpenStreetMap (por ejemplo «kerb», «surface», «tactile_paving»), además del título.

## v65.1-cc2612p

Prueba 15.

### Ajustes
- Lista de preguntas: barra nueva arriba para filtrar por «Todas / Activadas / Desactivadas», filtrar por tema (peatón, silla de ruedas, ciclista, automóvil y otros) y ordenar por prioridad o por nombre.
- Lista de preguntas: cada renglón muestra el número de su prioridad. El número es el real aunque la lista esté filtrada u ordenada por nombre.
- Los filtros y el orden por nombre son solo una forma de ver la lista: no cambian la prioridad. Arrastrar para cambiar la prioridad solo funciona viendo todas, todos los temas y en orden de prioridad.

## v65.1-cc2612o

Prueba 14.

### Preguntas
- «Responder solo preguntas cercanas» ahora viene en «Cerca (30 m)». Quien ya había elegido un nivel en Ajustes lo conserva.
- La pregunta del libro de cumbre vuelve a no mostrarse en Colombia. Las otras 11 habilitadas en la prueba 12 siguen.

### Mapa
- Pantalla gris: ya no existe «Continuar sin ubicación». Calle Completa es para terreno y no se usa sin GPS: la pantalla sigue hasta que el teléfono ubique.
- Pantalla gris: se corrigió que los botones no respondían al tocarlos. «Activar ubicación» abre el permiso o los ajustes de ubicación del teléfono.
- La pantalla gris vuelve a salir si se apaga la ubicación con la app abierta. Una pérdida corta de señal no la trae de vuelta.

## v65.1-cc2612n

Prueba 13.

### Preguntas
- Varias fotos por opción: las opciones que tienen más fotos muestran un «+» en la esquina. Al tocarlo se abren las fotos una por una, con flechas para pasar. Por ahora lo tienen cinco superficies (asfalto, concreto, adoquín de concreto, adoquín de piedra y compactado), con las fotos que la app ya traía; queda listo para cargar las fotos de Bogotá.
- Ajuste nuevo «Responder solo preguntas cercanas», con tres niveles: cerca (30 m), medio cerca (100 m) y cualquier distancia. Cada toque en el ajuste pasa al siguiente nivel. Viene en «cualquier distancia», como hasta ahora. Con un límite puesto, al tocar una pregunta lejana sale un aviso y no se abre.

### Mapa
- Pantalla gris al abrir la app hasta que el teléfono encuentre la ubicación. Se quita sola con la primera ubicación. Siempre hay un botón «Continuar sin ubicación», y si la ubicación está apagada o sin permiso, otro para activarla.

## v65.1-cc2612m

Prueba 12.

### Preguntas
- Se habilitaron en Colombia las 12 preguntas que StreetComplete solo mostraba en otros países: ciclorrutas y su sentido, ciclomotores en ciclorrutas, referencia de entradas de edificios, diámetro y referencia de hidrantes, pago en efectivo, referencia y horarios de recogida de buzones, autoservicio en estaciones de gasolina, libro de cumbre y leña en sitios de fogata.

## v65.1-cc2612l

Prueba 11.

### Preguntas
- Botón para repetir la última respuesta: después de responder una pregunta, en la siguiente pregunta del mismo tipo aparece abajo un botón con una flecha circular y lo que se va a escribir (por ejemplo «↻ kerb=lowered»). Un toque responde lo mismo. Solo recuerda las respuestas mientras la app está abierta.
- Opción nueva «Baldosa o tableta» en las preguntas de superficie (surface=tiles). La imagen es un dibujo provisional hasta tener una foto de Bogotá.
- Se quitaron tres preguntas que no aplican a Colombia: monograma real de los buzones británicos, tipo de policía italiana y depósitos de sal para la nieve.

### Sonido
- El sonido al responder ya no depende de los «Sonidos al tocar» del teléfono: suena siempre que «Sonido al responder» esté encendido en Ajustes. Sigue usando el volumen de sonidos del sistema y se calla con el teléfono en silencio.

### Mapa
- La superposición «Edificios» arranca en 2D (plano). El botón «2D / 3D» sigue disponible.

## v65.1-cc2612k

Prueba 10.

### Mapa
- En la superposición «Edificios» hay un botón «3D / 2D» encima de la brújula. Al tocarlo, los edificios se ven planos (2D) o levantados con su altura (3D). La app recuerda la elección.

## v65.1-cc2612j

Prueba 09.

### Mapa
- Cuando la brújula del teléfono no está calibrada, aparece el aviso «Brújula sin calibrar» encima del botón de ubicación. Al tocarlo explica cómo calibrarla (alejarse de metales e imanes y dibujar un ocho en el aire con el teléfono). El aviso se quita solo.

### Ajustes
- Los nombres de los idiomas empiezan con mayúscula, en Ajustes y en la lista de idiomas.

## v65.1-cc2612i

Prueba 08.

### Preguntas
- Pregunta nueva en los cruces peatonales: «¿Este cruce peatonal es elevado, al nivel del andén?». «Sí» escribe traffic_calming=table. «No» no escribe nada en OpenStreetMap: solo oculta la pregunta en este teléfono.

### Sonido
- Al responder suena un acorde suave propio, en lugar del «plop» de StreetComplete. Se apaga en Ajustes, «Sonido al responder».

### Notificaciones
- La app pide el permiso de notificaciones después de la primera respuesta. Sin él, en Android 13 o posterior no aparecía el recordatorio de respuestas sin subir.
- Un recordatorio invita a volver a mapear el fin de semana siguiente a la última vez que se respondió algo.

### Proyectos
- Los enlaces y códigos QR de los proyectos usan la dirección propia https://callecompleta.ac3.org.co/s. Ya no se aceptan los de StreetComplete.

### Ajustes
- La sección de depuración está en español.

## v65.1-cc2612h

### Instalación
- Las compilaciones de prueba se firman con una llave fija de AC3. Desde esta versión, una prueba nueva se instala encima de la anterior sin desinstalar.

## v65.1-cc2612g

Prueba 07.

### Acerca de
- «Donar» ahora se llama «Donar a StreetComplete» y aclara que va al autor de la app original, no a AC3.
- «Preguntas frecuentes» abre la página propia de Calle Completa en el wiki de OpenStreetMap.
- La versión tiene numeración propia. Las compilaciones de prueba muestran además de qué commit salieron.
- Las novedades de Calle Completa aparecen en el registro de cambios de la app, encima de las de StreetComplete.

### Mapeo
- Junto al botón de ubicación aparece la precisión del GPS, por ejemplo «±4 m».
- Antes de tomar la foto para la sugerencia (simulada) de la IA, la app pide procurar que no salgan personas ni placas, y luego muestra la foto para usarla o repetirla. La foto sigue sin enviarse a ningún lado y se borra del teléfono.

### Sincronización
- Los datos ya descargados no se refrescan solos mientras haya una pregunta o un elemento abierto.

## v65.1-cc2612f

Prueba 06.

### Acerca de y créditos
- «Basada en StreetComplete» aparece junto al logo.
- La frase de autoría reconoce el apoyo de Rumbo Digital.
- Nuevo renglón «Apoyar a AC3», que abre la campaña de las mapatones.
- Se quitó el enlace al proyecto de traducción de StreetComplete.
- En Créditos, los idiomas se ordenan sin tener en cuenta tildes ni mayúsculas.
- En Créditos, las frases sobre proyectos e ilustraciones salen en español.

### Reportes
- «Notificar errores» abre el correo con la versión, el modelo del dispositivo y el idioma ya escritos.
- «Reportar en GitHub» abre un reporte nuevo en el repositorio público de reportes, con esos mismos tres datos. No se incluyen datos personales ni ubicación.

### Textos
- Español neutro, tuteando, en el modo equipo y en el ajuste de botones de zoom.
- El proyecto por defecto se llama «Sin proyecto».
- Opciones de repreguntar: «El doble de tiempo», «Normal», «La mitad del tiempo».

### Mapeo
- En vías de más de 150 m, la pregunta recuerda que la vía se puede cortar si no es igual en todo el tramo.
- En la pregunta de superficie de aceras, primero aparecen las superficies más comunes en Colombia.
- En la capa de aceras se puede seleccionar una acera dibujada como línea aparte, para dividirla.
- Al cortar una vía, si estás a menos de 30 m de ella, la app pregunta una vez si pone la cruz donde estás parado.
- En las preguntas de acceso en silla de ruedas hay una respuesta nueva, «Agregar una descripción de la accesibilidad» (`wheelchair:description`). Traído de SCEE, de Helium314.

### Sincronización
- Aviso visible cuando una respuesta no se publica por un conflicto con OpenStreetMap.
- Los datos descargados se refrescan a los 30 minutos (antes, 12 horas).
- Notificación «Respuestas sin subir» una hora después de la última respuesta que no se publicó. Solo sale si las notificaciones de la app están permitidas en el teléfono; la app todavía no pide ese permiso.

### Formularios
- Un aro late alrededor del botón ✓ cuando la respuesta está lista para confirmar.
- En las preguntas de una sola opción con imágenes, las opciones no elegidas se atenúan.
- El botón de cámara de la sugerencia (simulada) lleva el recuadro «IA».
