package co.org.ac3.callecompleta

/** Comentario en español para los changesets de Calle Completa.
 *
 *  StreetComplete trae los comentarios fijos en inglés dentro de cada tipo de pregunta. Aquí se
 *  traducen a partir de ese texto, para no modificar cada pregunta y poder traer sin conflictos
 *  los cambios del original. Si aparece un comentario nuevo sin traducir, se usa uno general. */
fun comentarioEnEspanol(original: String): String = COMENTARIOS[original] ?: COMENTARIO_GENERAL

internal const val COMENTARIO_GENERAL = "Completar datos del mapa en terreno"

internal val COMENTARIOS: Map<String, String> = mapOf(
    "Add footway path surfaces" to
        "Indicar la superficie de la parte peatonal",
    "Add parking charges" to
        "Indicar la tarifa del estacionamiento",
    "Add whether public transport stops are lit" to
        "Indicar si los paraderos tienen iluminación",
    "Determine bus/tram stop refs" to
        "Indicar el código de los paraderos",
    "Determine emergency access point refs" to
        "Indicar el código de los puntos de acceso de emergencia",
    "Determine fire hydrant refs" to
        "Indicar el código de los hidrantes",
    "Determine information board names" to
        "Indicar el nombre de los tableros informativos",
    "Determine on which level shops are in a building" to
        "Indicar en qué piso del edificio están los locales",
    "Determine on which level things are in a building" to
        "Indicar en qué piso del edificio están los elementos",
    "Determine place names" to
        "Indicar el nombre de los lugares",
    "Determine public transport stop names" to
        "Indicar el nombre de los paraderos",
    "Determine road names and types" to
        "Indicar el nombre y el tipo de las calles",
    "Determine road widths" to
        "Indicar el ancho de las calles",
    "Determine roads lane count" to
        "Indicar el número de carriles de las calles",
    "Determine the heights of kerbs" to
        "Indicar el tipo de bordillo",
    "Determine the heights of kerbs at crossings" to
        "Indicar el tipo de bordillo en los cruces",
    "Determine whether ATM allows depositing cash" to
        "Indicar si el cajero permite consignar efectivo",
    "Determine whether amenities are inside buildings" to
        "Indicar si los elementos están dentro de edificios",
    "Determine whether any glass or just glass bottles can be recycled here" to
        "Indicar si se recicla todo tipo de vidrio o solo botellas",
    "Determine whether building construction is now completed" to
        "Indicar si ya terminó la construcción del edificio",
    "Determine whether buildings are fully underground" to
        "Indicar si los edificios son totalmente subterráneos",
    "Determine whether road construction is now completed" to
        "Indicar si ya terminó la obra de la vía",
    "Specified if firewood is provided" to
        "Indicar si se ofrece leña",
    "Specify ATM operator" to
        "Indicar el operador del cajero automático",
    "Specify Italian police types" to
        "Indicar el tipo de policía italiana",
    "Specify MTB difficulty" to
        "Indicar la dificultad para bicicleta de montaña",
    "Specify access to places" to
        "Indicar quién puede entrar a los lugares",
    "Specify beach surface" to
        "Indicar la superficie de la playa",
    "Specify bicycle parking access" to
        "Indicar quién puede usar el estacionamiento de bicicletas",
    "Specify bicycle parking capacities" to
        "Indicar la capacidad del estacionamiento de bicicletas",
    "Specify bicycle parking fees" to
        "Indicar si se cobra el estacionamiento de bicicletas",
    "Specify bicycle parking types" to
        "Indicar el tipo de estacionamiento de bicicletas",
    "Specify bicycle parkings covers" to
        "Indicar si el estacionamiento de bicicletas tiene techo",
    "Specify bicycle rental capacities" to
        "Indicar la capacidad del alquiler de bicicletas",
    "Specify bicycle rental types" to
        "Indicar el tipo de alquiler de bicicletas",
    "Specify board types" to
        "Indicar el tipo de tablero informativo",
    "Specify boats for rental" to
        "Indicar qué embarcaciones se alquilan",
    "Specify bollard types" to
        "Indicar el tipo de bolardo",
    "Specify bridge structures" to
        "Indicar la estructura de los puentes",
    "Specify building and roof levels" to
        "Indicar los pisos de los edificios y del techo",
    "Specify building types" to
        "Indicar el tipo de edificio",
    "Specify camera types" to
        "Indicar el tipo de cámara",
    "Specify car wash types" to
        "Indicar el tipo de lavadero de carros",
    "Specify charging station operators" to
        "Indicar el operador de las estaciones de carga",
    "Specify charging station sockets" to
        "Indicar los conectores de las estaciones de carga",
    "Specify clothing bin operators" to
        "Indicar el operador de los contenedores de ropa",
    "Specify cooking fuel" to
        "Indicar el combustible de los asadores",
    "Specify cycle barrier installation" to
        "Indicar cómo está instalada la barrera para bicicletas",
    "Specify cycle barrier types" to
        "Indicar el tipo de barrera para bicicletas",
    "Specify cycleway path surfaces" to
        "Indicar la superficie de la parte para bicicletas",
    "Specify cycleways width" to
        "Indicar el ancho de las ciclorrutas",
    "Specify defibrillator location" to
        "Indicar la ubicación del desfibrilador",
    "Specify drinking water types" to
        "Indicar el tipo de punto de agua potable",
    "Specify entrance identifications" to
        "Indicar la identificación de las entradas",
    "Specify features of bicycle repair stations" to
        "Indicar qué ofrecen los puntos de reparación de bicicletas",
    "Specify ferry access for bicycles" to
        "Indicar si el ferri lleva bicicletas",
    "Specify ferry access for hgv" to
        "Indicar si el ferri lleva camiones",
    "Specify ferry access for motor vehicles" to
        "Indicar si el ferri lleva vehículos de motor",
    "Specify ferry access for pedestrians" to
        "Indicar si el ferri lleva peatones",
    "Specify fire hydrant diameters" to
        "Indicar el diámetro de los hidrantes",
    "Specify fire hydrant positions" to
        "Indicar la posición de los hidrantes",
    "Specify fire hydrant types" to
        "Indicar el tipo de hidrante",
    "Specify first aid kit location" to
        "Indicar la ubicación del botiquín",
    "Specify how paths and barriers intersect" to
        "Indicar cómo se cruzan los caminos y las barreras",
    "Specify how roads and barriers intersect" to
        "Indicar cómo se cruzan las calles y las barreras",
    "Specify if a moped is allowed on the cycleway" to
        "Indicar si se permiten ciclomotores en la ciclorruta",
    "Specify if cars can charge at charging stations" to
        "Indicar si las estaciones de carga sirven para carros",
    "Specify if there is a sanitary dump station at camp or caravan site" to
        "Indicar si hay punto de vaciado de aguas residuales para casas rodantes",
    "Specify in which direction cyclists may ride this path" to
        "Indicar en qué sentido pueden ir las bicicletas",
    "Specify leaf types" to
        "Indicar el tipo de hoja de los árboles",
    "Specify line_attachment power support" to
        "Indicar cómo se sujetan los cables al poste de energía",
    "Specify maximum allowed weights" to
        "Indicar el peso máximo permitido",
    "Specify maximum heights" to
        "Indicar la altura máxima permitida",
    "Specify maximum physical heights" to
        "Indicar la altura física máxima",
    "Specify memorial types" to
        "Indicar el tipo de monumento conmemorativo",
    "Specify motorcycle parking capacities" to
        "Indicar la capacidad del estacionamiento de motos",
    "Specify motorcycle parking fees" to
        "Indicar si se cobra el estacionamiento de motos",
    "Specify motorcycle parking surface" to
        "Indicar la superficie del estacionamiento de motos",
    "Specify motorcycle parkings covers" to
        "Indicar si el estacionamiento de motos tiene techo",
    "Specify orchard produces" to
        "Indicar qué se cultiva en el huerto de frutales",
    "Specify parcel locker brand" to
        "Indicar la marca de los casilleros de paquetes",
    "Specify parking access" to
        "Indicar quién puede usar el estacionamiento",
    "Specify parking types" to
        "Indicar el tipo de estacionamiento",
    "Specify path surfaces" to
        "Indicar la superficie de los caminos",
    "Specify paths smoothness" to
        "Indicar el estado de la superficie de los caminos",
    "Specify pitch surfaces" to
        "Indicar la superficie de las canchas",
    "Specify postbox refs" to
        "Indicar el código de los buzones",
    "Specify postbox royal cyphers" to
        "Indicar el monograma real de los buzones",
    "Specify power poles material type" to
        "Indicar el material de los postes de energía",
    "Specify railway crossing barriers type" to
        "Indicar el tipo de barrera en los pasos a nivel",
    "Specify religion for places of worship" to
        "Indicar la religión de los lugares de culto",
    "Specify religion for wayside shrines" to
        "Indicar la religión de los altares del camino",
    "Specify road smoothness" to
        "Indicar el estado de la superficie de las calles",
    "Specify road surfaces" to
        "Indicar la superficie de las calles",
    "Specify roof shapes" to
        "Indicar la forma de los techos",
    "Specify shelter capacities" to
        "Indicar la capacidad de los refugios",
    "Specify sidewalk surfaces" to
        "Indicar la superficie de los andenes (aceras)",
    "Specify speed limits" to
        "Indicar los límites de velocidad",
    "Specify sport played on pitches" to
        "Indicar el deporte que se practica en las canchas",
    "Specify step counts" to
        "Indicar el número de escalones",
    "Specify stile types" to
        "Indicar el tipo de paso sobre la cerca",
    "Specify stiles step count" to
        "Indicar el número de escalones del paso sobre la cerca",
    "Specify street/place names to addresses" to
        "Indicar la calle o el lugar de las direcciones",
    "Specify surfaces" to
        "Indicar el tipo de superficie",
    "Specify toilet fees" to
        "Indicar si se cobra por usar los baños",
    "Specify tracktypes" to
        "Indicar la firmeza de los caminos rurales",
    "Specify traffic calming types" to
        "Indicar el tipo de reductor de velocidad",
    "Specify type of barriers" to
        "Indicar el tipo de barrera",
    "Specify type of entrances" to
        "Indicar el tipo de entrada",
    "Specify type of recycling amenities" to
        "Indicar el tipo de punto de reciclaje",
    "Specify type of tourist information facilities" to
        "Indicar el tipo de información turística",
    "Specify what can be recycled in recycling containers" to
        "Indicar qué se puede reciclar en los contenedores",
    "Specify wheelchair accessibility of toilets" to
        "Indicar el acceso en silla de ruedas a los baños",
    "Specify wheelchair accessibility of toilets in places" to
        "Indicar el acceso en silla de ruedas a los baños de los lugares",
    "Specify whether a shower has hot water" to
        "Indicar si la ducha tiene agua caliente",
    "Specify whether aerial ways can be used both ways" to
        "Indicar si el cable aéreo funciona en ambos sentidos",
    "Specify whether bicycle shops offer repairs" to
        "Indicar si las tiendas de bicicletas hacen reparaciones",
    "Specify whether bicycles can be charged at charging stations" to
        "Indicar si las estaciones de carga sirven para bicicletas",
    "Specify whether bicycles can be taken on aerialway" to
        "Indicar si se pueden llevar bicicletas en el cable aéreo",
    "Specify whether charging stations can be locked" to
        "Indicar si los puntos de carga tienen seguro",
    "Specify whether combined foot- and cycleways are segregated" to
        "Indicar si las bicicletas y los peatones van separados",
    "Specify whether crosswalks have tactile paving" to
        "Indicar si los cruces peatonales tienen losetas podotáctiles",
    "Specify whether grit bins are seasonal" to
        "Indicar si los depósitos de arena o sal son de temporada",
    "Specify whether kerbs have tactile paving" to
        "Indicar si los bordillos tienen losetas podotáctiles",
    "Specify whether narrow roads are one-ways" to
        "Indicar si las calles angostas son de un solo sentido",
    "Specify whether parking requires a fee" to
        "Indicar si se cobra el estacionamiento",
    "Specify whether pedestrian crossings have islands" to
        "Indicar si los cruces peatonales tienen isla",
    "Specify whether pedestrian crossings have markings" to
        "Indicar si los cruces peatonales están pintados",
    "Specify whether pedestrian crossings have traffic signals" to
        "Indicar si los cruces peatonales tienen semáforo",
    "Specify whether pitches are lit" to
        "Indicar si las canchas tienen iluminación",
    "Specify whether place provides internet access" to
        "Indicar si el lugar ofrece internet",
    "Specify whether places are gluten-free" to
        "Indicar si los lugares ofrecen comida sin gluten",
    "Specify whether places are halal" to
        "Indicar si los lugares ofrecen comida halal",
    "Specify whether places are kosher" to
        "Indicar si los lugares ofrecen comida kósher",
    "Specify whether places take fees to visit" to
        "Indicar si se cobra la entrada a los lugares",
    "Specify whether public transport stops have benches" to
        "Indicar si los paraderos tienen banca",
    "Specify whether public transport stops have bins" to
        "Indicar si los paraderos tienen caneca",
    "Specify whether public transport stops have shelters" to
        "Indicar si los paraderos tienen techo",
    "Specify whether public transport stops have tactile paving" to
        "Indicar si los paraderos tienen losetas podotáctiles",
    "Specify whether roads have lane markings" to
        "Indicar si las calles tienen carriles pintados",
    "Specify whether roads have sidewalks" to
        "Indicar si las calles tienen andenes (aceras)",
    "Specify whether steps have a ramp" to
        "Indicar si las escaleras tienen rampa",
    "Specify whether steps have handrails" to
        "Indicar si las escaleras tienen pasamanos",
    "Specify whether summit crosses are present" to
        "Indicar si hay cruz en la cima",
    "Specify whether summit registers are present" to
        "Indicar si hay libro de registro en la cima",
    "Specify whether there are crossings at intersections of paths and roads" to
        "Indicar si hay cruce donde se encuentran caminos y calles",
    "Specify whether there are cycleways" to
        "Indicar si hay ciclorruta o ciclovía",
    "Specify whether there are showers available" to
        "Indicar si hay duchas",
    "Specify whether there is drinking water" to
        "Indicar si hay agua potable",
    "Specify whether there is electricity available" to
        "Indicar si hay electricidad",
    "Specify whether there is street parking and what kind" to
        "Indicar si se puede estacionar en la calle y de qué forma",
    "Specify whether traffic signals have a button for pedestrians" to
        "Indicar si los semáforos tienen botón para peatones",
    "Specify whether traffic signals have sound signals" to
        "Indicar si los semáforos tienen señal sonora",
    "Specify whether traffic signals have tactile indications that it's safe to cross" to
        "Indicar si los semáforos tienen señal táctil para cruzar",
    "Specify whether various amenities are covered" to
        "Indicar si los elementos tienen techo",
    "Specify whether water is drinkable" to
        "Indicar si el agua es potable",
    "Specify whether ways are lit" to
        "Indicar si las vías tienen alumbrado",
    "Specify which way leads up (where mtb:scale:uphill is present)" to
        "Indicar hacia dónde sube el camino",
    "Specify which way leads up for steps" to
        "Indicar hacia dónde suben las escaleras",
    "Specify width of opening" to
        "Indicar el ancho del paso",
    "Survey artwork type" to
        "Revisar en terreno el tipo de obra de arte",
    "Survey availability of air compressors" to
        "Revisar en terreno si hay compresor de aire",
    "Survey availability of air conditioning" to
        "Revisar en terreno si hay aire acondicionado",
    "Survey availability of baby changing tables" to
        "Revisar en terreno si hay cambiador de bebés",
    "Survey availability of handwashing capabilities" to
        "Revisar en terreno si hay dónde lavarse las manos",
    "Survey buildings" to
        "Revisar edificios en terreno",
    "Survey hairdresser's customers" to
        "Revisar en terreno a quién atiende la peluquería",
    "Survey healthcare specialties" to
        "Revisar en terreno las especialidades médicas",
    "Survey housenumbers" to
        "Revisar en terreno los números de las direcciones",
    "Survey if places still exist" to
        "Revisar en terreno si los lugares siguen existiendo",
    "Survey if vacant places are still vacant" to
        "Revisar en terreno si los locales vacíos siguen vacíos",
    "Survey opening hours" to
        "Revisar en terreno los horarios de atención",
    "Survey postbox collection times" to
        "Revisar en terreno los horarios de recogida del buzón",
    "Survey shop types" to
        "Revisar en terreno el tipo de tienda",
    "Survey shops, places etc." to
        "Revisar en terreno tiendas, locales y otros lugares",
    "Survey small map features" to
        "Revisar en terreno elementos pequeños del mapa",
    "Survey tactile paving on steps" to
        "Revisar en terreno si las escaleras tienen losetas podotáctiles",
    "Survey toilet availabilities" to
        "Revisar en terreno si hay baños",
    "Survey what a vending machine sells" to
        "Revisar en terreno qué vende la máquina dispensadora",
    "Survey wheelchair accessibility of outside places" to
        "Revisar en terreno el acceso en silla de ruedas a los lugares al aire libre",
    "Survey wheelchair accessibility of places" to
        "Revisar en terreno el acceso en silla de ruedas a los lugares",
    "Survey wheelchair accessibility of public transport platforms" to
        "Revisar en terreno el acceso en silla de ruedas a los paraderos y plataformas",
    "Survey whether benches have backrests" to
        "Revisar en terreno si las bancas tienen espaldar",
    "Survey whether bicycle shop sells second-hand bicycles" to
        "Revisar en terreno si la tienda vende bicicletas usadas",
    "Survey whether fuel stations provide self-service" to
        "Revisar en terreno si la estación de servicio es de autoservicio",
    "Survey whether laundries provide self-service" to
        "Revisar en terreno si las lavanderías son de autoservicio",
    "Survey whether one can camp with caravans here" to
        "Revisar en terreno si se puede acampar con casa rodante",
    "Survey whether opening hours are signed" to
        "Revisar en terreno si el horario está a la vista",
    "Survey whether payment with cards is accepted" to
        "Revisar en terreno si se puede pagar con tarjeta",
    "Survey whether payment with cash is accepted" to
        "Revisar en terreno si se puede pagar en efectivo",
    "Survey whether places have seating" to
        "Revisar en terreno si los lugares tienen mesas o asientos",
    "Survey whether places have vegan food" to
        "Revisar en terreno si hay comida vegana",
    "Survey whether places have vegetarian food" to
        "Revisar en terreno si hay comida vegetariana",
    "Survey whether shop offers public pump" to
        "Revisar en terreno si la tienda presta bomba de aire",
    "Survey whether smoking is allowed or prohibited" to
        "Revisar en terreno si se permite fumar",
    "Survey whether tents may be used here" to
        "Revisar en terreno si se puede acampar con carpa",
    "Survey whether this site has cabins" to
        "Revisar en terreno si el lugar tiene cabañas",
)
