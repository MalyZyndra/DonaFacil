# DonaFácil

Proyecto académico de Ingeniería de Software orientado a la gestión de donaciones de alimentos, solicitudes de beneficiarios y coordinación de envíos.

## Descripción

La implementación representa el modelo de clases desarrollado en el informe de la Entrega 2, incorporando sus atributos, métodos, relaciones de herencia y asociaciones.

El proyecto está desarrollado en Java y utiliza objetos y colecciones en memoria.

## Funcionalidades implementadas

- Gestión de usuarios mediante herencia.
- Registro y consulta de ítems mediante un catálogo.
- Creación de solicitudes de beneficiarios.
- Registro de cantidades solicitadas y donadas.
- Asociación de solicitudes con donaciones.
- Cálculo del promedio de ítems por donación.
- Registro y selección de zonas.
- Generación simulada y selección de rutas.
- Coordinación de envíos.
- Validación de datos y consistencia de asociaciones.

## Diagramas de secuencia implementados

### Creación de objetos: añadirItem(numSerie, cantidad)

El beneficiario consulta su catálogo para encontrar el ítem solicitado. Si no existe una solicitud actual, crea una nueva. Posteriormente, incorpora una instancia de Item_Solicitud con el ítem y la cantidad correspondiente.

### Cálculo sobre objetos existentes: promedioItems()

El donador recorre sus donaciones, obtiene el número de líneas de ítems de cada una y calcula su promedio.

## Estructura del repositorio

- src/: clases del modelo y programa principal.
- tests/: pruebas funcionales.
- out/: archivos compilados, excluidos del repositorio.
- modelos/: archivos UML usados en el informe

## Requisitos

- JDK 17 o superior.
- Git, para clonar el repositorio.

## Compilación

Desde la carpeta raíz del proyecto, ejecutar:

    mkdir -p out
    javac -encoding UTF-8 -d out src/*.java tests/*.java

## Ejecución

    java -cp out Main

El programa principal demuestra la creación de una solicitud y el cálculo del promedio de ítems por donación.

## Pruebas funcionales

    java -cp out PruebasSolicitud
    java -cp out PruebasDonaciones
    java -cp out PruebasRutasEnvios

### Resultados

| Conjunto de pruebas | Aprobadas | Fallidas |
|---|---:|---:|
| Solicitudes y catálogo | 19 | 0 |
| Donaciones | 15 | 0 |
| Rutas y envíos | 17 | 0 |
| Total | 51 | 0 |

## Alcance y limitaciones

- La información se almacena temporalmente en memoria.
- No se utiliza una base de datos.
- No se incluye una interfaz gráfica.
- El cálculo de rutas es una simulación y no utiliza servicios cartográficos.
- El promedio de ítems considera el número de líneas de donación, no la cantidad total de unidades.
- Algunas multiplicidades obligatorias del modelo pueden encontrarse temporalmente incompletas durante la construcción de los objetos.
