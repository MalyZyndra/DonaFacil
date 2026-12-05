# DonaFácil

Proyecto académico de Ingeniería de Software orientado a la gestión de donaciones de alimentos, solicitudes de beneficiarios y coordinación de envíos.

## Descripción

La implementación se basa en el modelo de clases desarrollado en el informe de la Entrega 2, respetando sus atributos, operaciones principales, relaciones de herencia, asociaciones y navegabilidad.

El proyecto está desarrollado en Java y utiliza objetos y colecciones en memoria.

## Funcionalidades implementadas

- Representación de los distintos tipos de usuarios mediante herencia.
- Registro y consulta de ítems mediante un catálogo.
- Creación de solicitudes de beneficiarios.
- Registro de cantidades solicitadas y donadas.
- Asociación de solicitudes con donaciones.
- Cálculo del promedio de ítems por donación.
- Representación de zonas y rutas.
- Asociación de envíos con zonas, rutas y donaciones.
- Asociación de coordinadores con envíos.
- Validación de datos y prevención de asociaciones duplicadas.

## Diagramas de secuencia implementados

### Creación de objetos: anadirItem(numSerie, cantidad)

El beneficiario consulta su catálogo para encontrar el ítem solicitado. Si no existe una solicitud actual, crea una nueva. Posteriormente, incorpora una instancia de Item_Solicitud con el ítem y la cantidad correspondiente.

La operación retorna el nombre del ítem incorporado.

### Cálculo sobre objetos existentes: promedioItems()

El donador recorre sus donaciones, obtiene el número de líneas de ítems de cada una mediante cantidadItemsDonacion() y calcula su promedio.

Si el donador no tiene donaciones, la operación retorna 0.0.

## Estructura del repositorio

- src/: clases del modelo y programa principal.
- tests/: pruebas funcionales.
- out/: archivos compilados, excluidos del repositorio.
- modelos/: archivos UML utilizados en el informe, editables mediante Draw.io.

## Requisitos

- JDK 17 o superior.
- Git, para clonar el repositorio.

La implementación fue probada utilizando JDK 25.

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
| Solicitudes y catálogo | 21 | 0 |
| Donaciones | 14 | 0 |
| Rutas y envíos | 15 | 0 |
| Total | 50 | 0 |

## Alcance y limitaciones

- La información se almacena temporalmente en memoria.
- No se utiliza una base de datos.
- No se incluye una interfaz gráfica.
- Las zonas y rutas se representan mediante objetos, sin implementar algoritmos de cálculo de rutas ni mecanismos de selección de zonas.
- El promedio de ítems considera el número de líneas de donación, no la cantidad total de unidades.
- La asociación entre Donador y Donacion es unidireccional, por lo que no se verifica la pertenencia exclusiva de una donación a un donador.
- Las multiplicidades obligatorias del modelo no se garantizan en todos los estados de los objetos.
- Se conservan constructores, getters, setters y métodos auxiliares necesarios para inicializar objetos y establecer las asociaciones del modelo.
