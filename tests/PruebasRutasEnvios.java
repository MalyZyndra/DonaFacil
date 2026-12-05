import java.time.LocalDate;

public class PruebasRutasEnvios {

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

        System.out.println("=== PRUEBAS DE RUTAS Y ENVIOS ===");

        Coordinador coordinador = new Coordinador(
            1, "Coordinador de prueba",
            "coord@ejemplo.com", "Lun-Vie 09:00-18:00"
        );

        Zona zona = new Zona(
            "-36.827,-73.050", 12.5, "Centro Concepcion"
        );

        Ruta ruta = new Ruta(
            "Punto A -> Punto B", 15.0, 8.0
        );

        Donacion donacion = new Donacion(
            10, LocalDate.now(), "Disponible"
        );

        donacion.agregarItem(new Item(401, "Aceite"));
        donacion.agregarItem(new Item(402, "Azucar"));

        Envio envio = new Envio(
            5001, "Programado", LocalDate.now()
        );

        // Prueba 1: Atributos de Zona
        verificar(
            zona.getNombre().equals("Centro Concepcion")
            && zona.getArea() == 12.5
            && zona.getCoord().equals("-36.827,-73.050"),
            "Zona mantiene sus atributos"
        );

        // Prueba 2: Atributos de Ruta
        verificar(
            ruta.getTrayectoria().equals("Punto A -> Punto B")
            && ruta.getTiempoEstimado() == 15.0
            && ruta.getDistancia() == 8.0,
            "Ruta mantiene sus atributos"
        );

        // Prueba 3: Asociacion Envio-Zona
        envio.setZona(zona);

        verificar(
            envio.getZona() == zona,
            "Envio mantiene referencia a Zona"
        );

        // Prueba 4: Asociacion Envio-Ruta
        envio.setRuta(ruta);

        verificar(
            envio.getRuta() == ruta,
            "Envio mantiene referencia a Ruta"
        );

        // Prueba 5: Asociacion Envio-Donacion
        envio.agregarDonacion(donacion);

        verificar(
            envio.getDonaciones().contains(donacion),
            "Envio mantiene sus donaciones"
        );

        // Prueba 6: Asociacion Coordinador-Envio
        coordinador.coordinarEnvio(envio);

        verificar(
            coordinador.getEnviosCoordinados().contains(envio),
            "Coordinador mantiene sus envios"
        );

        // Prueba 7: No duplicar donaciones
        envio.agregarDonacion(donacion);

        verificar(
            envio.getDonaciones().size() == 1,
            "No se duplican donaciones en un envio"
        );

        // Prueba 8: No duplicar envios
        coordinador.coordinarEnvio(envio);

        verificar(
            coordinador.getEnviosCoordinados().size() == 1,
            "No se duplican envios coordinados"
        );

        // Prueba 9: Rechazar zona con area negativa
        try {
            new Zona("0,0", -1.0, "Zona invalida");
            verificar(false, "Rechazo de area negativa");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de area negativa");
        }

        // Prueba 10: Rechazar zona sin nombre
        try {
            new Zona("0,0", 10.0, "");
            verificar(false, "Rechazo de zona sin nombre");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de zona sin nombre");
        }

        // Prueba 11: Rechazar tiempo negativo
        try {
            new Ruta("A -> B", -5.0, 10.0);
            verificar(false, "Rechazo de tiempo negativo");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de tiempo negativo");
        }

        // Prueba 12: Rechazar distancia negativa
        try {
            new Ruta("A -> B", 5.0, -10.0);
            verificar(false, "Rechazo de distancia negativa");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de distancia negativa");
        }

        // Prueba 13: Rechazar donacion nula
        try {
            envio.agregarDonacion(null);
            verificar(false, "Rechazo de donacion nula");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de donacion nula");
        }

        // Prueba 14: Rechazar envio nulo
        try {
            coordinador.coordinarEnvio(null);
            verificar(false, "Rechazo de envio nulo");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de envio nulo");
        }

        // Prueba 15: Actualizar estado de Envio
        envio.setEstado("Entregado");

        verificar(
            envio.getEstado().equals("Entregado"),
            "Actualizacion del estado de envio"
        );

        System.out.println();
        System.out.println("=== RESULTADOS ===");
        System.out.println("Aprobadas: " + aprobadas);
        System.out.println("Fallidas: " + fallidas);

        if (fallidas > 0) {
            System.exit(1);
        }
    }
}
