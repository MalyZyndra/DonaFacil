# DonaFácil

Proyecto de Ingeniería de Software — Grupo 4.

## Descripción

DonaFácil es un sistema orientado a la gestión de donaciones y solicitudes de alimentos.

Esta implementación corresponde a la traducción a Java del diagrama de clases y los diagramas de secuencia desarrollados para la Entrega 2.

## Alcance

La implementación contempla:

- Clases y atributos definidos en el modelo.
- Relaciones de herencia.
- Asociaciones y navegabilidad mediante atributos de referencia.
- Multiplicidades representadas mediante colecciones.
- Operaciones definidas en el diagrama de clases.
- Implementación de las operaciones descritas en los diagramas de secuencia.

No se contempla una aplicación completamente funcional, interfaz gráfica, base de datos ni pruebas funcionales.

## Estructura del repositorio

- `src/`: implementación de las 14 clases del modelo.
- `modelos/`: diagramas UML del sistema.

## Operaciones implementadas

### Creación de solicitudes

- `Beneficiario.anadirItem()`
- `Catalogo.encontrarItem()`
- `Solicitud()`
- `Solicitud.anadirLineaSolicitud()`
- `Item_Solicitud()`
- `Item.nombre()`

### Cálculo del promedio de ítems por donación

- `Donador.promedioItems()`
- `Donacion.cantidadItemsDonacion()`

## Compilación

La implementación puede compilarse utilizando Java 17 o superior:

```bash
mkdir -p out
javac --release 17 -encoding UTF-8 -d out src/*.java
```

La compilación permite verificar la validez sintáctica del código. No se incliye un programa principal.
