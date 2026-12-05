public class PruebasSolicitud {

    private static int aprobadas = 0;
    private static int fallidas = 0;

    private static void verificar(boolean condicion, String nombre) {
        if (condicion) {
            System.out.println("[OK] " + nombre);
            aprobadas++;
        } else {
            System.out.println("[ERROR] " + nombre);
            fallidas++;
        }
    }

    public static void main(String[] args) {

        Catalogo catalogoPrincipal = new Catalogo();

    catalogoPrincipal.agregarItem(new Item(101, "Arroz"));
    catalogoPrincipal.agregarItem(new Item(102, "Leche"));
        Beneficiario beneficiario = new Beneficiario(
            1, "Beneficiario de prueba",
            "prueba@ejemplo.com", "Concepcion",
        catalogoPrincipal
        );

        // Prueba 1: Crear solicitud
        String nombrePrimero = beneficiario.anadirItem(101, 5);
    Solicitud solicitud = beneficiario.getSolicitud();

    verificar(
        "Arroz".equals(nombrePrimero),
        "Retorno correcto del nombre del primer item"
    );

        verificar(
            solicitud != null,
            "Creacion de solicitud"
        );

        // Prueba 2: Reutilizar solicitud existente
        String nombreSegundo = beneficiario.anadirItem(102, 3);
    Solicitud segunda = beneficiario.getSolicitud();

    verificar(
        "Leche".equals(nombreSegundo),
        "Retorno correcto del nombre del segundo item"
    );

        verificar(
            solicitud == segunda,
            "Reutilizacion de solicitud existente"
        );

        // Prueba 3: Cantidad de lineas
        verificar(
            solicitud.getLineasSolicitud().size() == 2,
            "Cantidad correcta de lineas"
        );

        // Prueba 4: Cantidad total
        verificar(
            solicitud.getCantidad() == 8,
            "Calculo correcto de cantidad total"
        );

        // Prueba 5: Item inexistente
        try {
            beneficiario.anadirItem(999, 2);
            verificar(false, "Rechazo de item inexistente");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de item inexistente");
        }

        // Prueba 6: Cantidad negativa
        try {
            beneficiario.anadirItem(101, -3);
            verificar(false, "Rechazo de cantidad negativa");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de cantidad negativa");
        }

        // Prueba 7: Cantidad cero
        try {
            beneficiario.anadirItem(101, 0);
            verificar(false, "Rechazo de cantidad cero");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de cantidad cero");
        }

        // Prueba 8: Integridad de la solicitud
        verificar(
            solicitud.getCantidad() == 8
            && solicitud.getLineasSolicitud().size() == 2,
            "Las operaciones invalidas no modifican la solicitud"
        );

        // Prueba 9: No crear solicitudes vacias
        Beneficiario otro = new Beneficiario(
            2, "Otro beneficiario", "contacto", "Hualpen",
        catalogoPrincipal
        );

        try {
            otro.anadirItem(999, 1);
        } catch (IllegalArgumentException e) {
            // Excepcion esperada
        }

        verificar(
            otro.getSolicitud() == null,
            "No se crean solicitudes vacias"
        );

        // Pruebas de Catalogo
        Catalogo catalogo = new Catalogo();
        Item pan = new Item(301, "Pan");
        catalogo.agregarItem(pan);
        catalogo.agregarItem(new Item(301, "Pan duplicado"));

        verificar(
            catalogo.encontrarItem(301) == pan,
            "Catalogo encuentra item por numSerie"
        );

        verificar(
            catalogo.encontrarItem(999) == null,
            "Catalogo retorna null si numSerie no existe"
        );

        verificar(
            catalogo.getItems().size() == 1,
            "Catalogo no duplica items con el mismo numSerie"
        );
    verificar(
    beneficiario.getCatalogo() == catalogoPrincipal,
    "Beneficiario mantiene referencia al catalogo"
    );

    verificar(
        beneficiario.getSolicitudes().size() == 1
        && beneficiario.getSolicitudes().contains(solicitud),
        "Beneficiario mantiene sus solicitudes"
    );

    verificar(
        otro.getSolicitudes().isEmpty(),
        "No se registran solicitudes invalidas"
    );
    Donacion donacion = new Donacion(
        500, java.time.LocalDate.now(), "Disponible"
    );

    donacion.agregarItem(
        catalogoPrincipal.encontrarItem(101), 5
    );

    solicitud.agregarDonacion(donacion);

    verificar(
        solicitud.getDonaciones().contains(donacion),
        "Solicitud mantiene sus donaciones"
    );

    solicitud.agregarDonacion(donacion);

    verificar(
        solicitud.getDonaciones().size() == 1,
        "Solicitud no duplica donaciones"
    );

    try {
        solicitud.agregarDonacion(null);
        verificar(false, "Rechazo de donacion nula");
    } catch (IllegalArgumentException e) {
        verificar(true, "Rechazo de donacion nula");
    }
    // Comprobar que solo se consultan items del catalogo asociado
    try {
        beneficiario.anadirItem(301, 1);
        verificar(false, "Beneficiario utiliza exclusivamente su catalogo");
    } catch (IllegalArgumentException e) {
        verificar(true, "Beneficiario utiliza exclusivamente su catalogo");
    }
        System.out.println();
        System.out.println("=== RESULTADOS ===");
        System.out.println("Aprobadas: " + aprobadas);
        System.out.println("Fallidas: " + fallidas);

        if (fallidas > 0) {
            System.exit(1);
        }
    }
}
