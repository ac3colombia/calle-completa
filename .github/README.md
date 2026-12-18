# Calle Completa

App de la Asociación de Cartografía Colaborativa de Colombia ([AC3](https://www.ac3.org.co)), capítulo de OpenStreetMap en Colombia, para completar los datos de andenes y calles en OpenStreetMap. La persona camina, la app le hace preguntas sencillas sobre lo que tiene al lado, y cada respuesta mejora el mapa.

**Estado:** en pruebas, solo para Android. Todavía no está publicada en ninguna tienda.

## Basada en StreetComplete

Calle Completa es una versión modificada de [StreetComplete](https://github.com/streetcomplete/StreetComplete), de Tobias Zwick y colaboradores. Casi todo lo que hace la app es trabajo de ellos. Su presentación original está en [README.md](../README.md). Licencia: GPL-3.0, igual que la original. Modificada desde el 16 de diciembre de 2026.

## Hecho con inteligencia artificial

Las modificaciones de este repositorio (código, textos, traducciones e ícono) las hace una inteligencia artificial, Claude, de Anthropic, por encargo y bajo la dirección de AC3. La aplicación original, StreetComplete, es obra de sus autores.

## Ramas

- `master`: copia del original. No se trabaja aquí.
- `calle-completa`: nuestros cambios.

## Qué cambia frente al original

- **Identidad:** nombre «Calle Completa», identificador `co.org.ac3.callecompleta` e ícono propio (`res/graphics/calle completa/`).
- **Colores:** los de AC3 (azul, coral y noche) en `ui/theme/Color.kt`, ajustados para que el texto tenga buen contraste en tema claro y oscuro.
- **Idioma:** la primera vez queda en español aunque el teléfono esté en otro idioma (`Preferences.kt`); después se puede cambiar en Ajustes. La opción de idioma lleva un globo (`ic_language_24.xml`, de Material Icons, Apache 2.0).
- **Mapa:** los bolardos y demás barreras puntuales se dibujan más pequeños y más claros (`MapStyle.kt`, `MapColors.kt`).
- **Inicio de sesión:** se pide desde la primera respuesta sin subir, no desde la tercera (`MainViewModelImpl.kt`).
- **Tema claro por defecto** (`Preferences.kt`).
- **Aviso de respuestas sin subir:** franja sobre el mapa mientras haya respuestas sin publicar y no se haya iniciado sesión; la estrella se atenúa mientras haya algo sin publicar (`MainScreenControls.kt`, `StarsCounter.kt`).
- **IA simulada (solo para pruebas):** en la pregunta de superficie de la vía hay un botón de cámara. La foto no se analiza ni se envía: se borra enseguida y la sugerencia es al azar; la persona siempre confirma (`co/org/ac3/callecompleta/BotonIaSimulada.kt`).
- **Logo de AC3** en la bienvenida y en «Acerca de» (`LogoAc3.kt`). Viene de https://github.com/ac3colombia/marca. Es marca de AC3 y **no** está cubierto por la licencia GPL del código.
- **Eventos cercanos de OSM:** a 30 km y hasta con tres meses de anticipación.
- **Estadísticas:** se apagó la consulta al servidor de StreetComplete, que no es público para otras apps.
- **«Proyectos»:** en español, los «preajustes» se llaman «proyectos» (solo el texto).
- **Reportes:** enlace a los issues de este repositorio en «Acerca de».
- **Créditos:** aviso «Basada en StreetComplete» en la bienvenida y en «Acerca de». Los créditos originales no se tocan.
- **Inicio de sesión:** registro OAuth 2 propio en openstreetmap.org, con la cuenta de OSM Colombia (cliente público, redirección `callecompleta://oauth`).
- **Ediciones en OSM:** comentario en español (`ComentariosChangeset.kt`), hashtags `#CalleCompleta` y `#AC3` en el comentario y en la etiqueta `hashtags`, `created_by=CalleCompleta <versión>` y la clave `CalleCompleta:quest_type`.
- **Errores y comentarios:** van a contacto@ac3.org.co, no a los autores originales.

Para ver la lista exacta de archivos: `git diff --stat master...calle-completa`

## Pendiente

- Servicios que todavía son de StreetComplete: estadísticas, fotos de las notas, lista de versiones bloqueadas y enlaces `streetcomplete.app`.
- Política de privacidad propia de AC3.
- Nombre en los demás idiomas: solo se cambió en español e inglés.
- Firma fija para los APK de prueba.

## Compilar

En GitHub: Actions > Build debug apk > Run workflow > rama `calle-completa`. En un computador: `./gradlew :androidApp:assembleDebug`.

## Traer cambios del original

Después de traerlos, revisar si hay comentarios de changeset nuevos (`grep -rh "override val changesetComment"`) y agregarlos traducidos en `ComentariosChangeset.kt`. Mientras tanto, esos salen con un comentario general en español.

```
git remote add upstream https://github.com/streetcomplete/StreetComplete.git
git fetch upstream
git checkout master && git merge --ff-only upstream/master && git push
git checkout calle-completa && git merge master
```
