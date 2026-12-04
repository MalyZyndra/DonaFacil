import java.time.LocalDate;
import java.util.List;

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
            1, "Coordinador de prueba", "coord@ejemplo.com", "Lun-Vie 09:00-18:00"
        );

        // Prueba 1: calcular rutas sin zona seleccionada lanza IllegalStateException
        try {
            coordinador.calcularRutas(List.of("-36.827,-73.050"));
            verificar(false, "Rechazo de calcularRutas sin zona seleccionada");
        } catch (IllegalStateException e) {
            verificar(true, "Rechazo de calcularRutas sin zona seleccionada");
        }

        Zona zonaCentro = new Zona("-36.827,-73.050", 12.5, "Centro Concepcion");
        Zona zonaNoRegistrada = new Zona("-36.790,-73.110", 8.0, "Hualpen");

        coordinador.registrarZona(zonaCentro);

        // Prueba 2: listado de zonas registradas
        verificar(
            coordinador.verZonas().size() == 1
            && coordinador.verZonas().contains(zonaCentro),
            "Registro y consulta de zonas disponibles"
        );

        // Prueba 3: rechazo de zona no registrada
        try {
            coordinador.seleccionarZona(zonaNoRegistrada);
            verificar(false, "Rechazo de seleccion de zona no registrada");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de seleccion de zona no registrada");
        }

        // Prueba 4: seleccion de zona valida
        coordinador.seleccionarZona(zonaCentro);
        verificar(
            coordinador.getZonaSeleccionada() == zonaCentro,
            "Seleccion correcta de zona registrada"
        );

        // Prueba 5: calculo de rutas y seleccion de ruta
        List<Ruta> rutasCalculadas = coordinador.calcularRutas(
            List.of("-36.820,-73.040", "-36.835,-73.055")
        );

        verificar(
            rutasCalculadas.size() >= 2,
            "Calculo genera rutas candidatas para la zona"
        );

        Ruta rutaElegida = rutasCalculadas.get(0);
        coordinador.seleccionarRuta(rutaElegida);

        verificar(
            coordinador.getRutaSeleccionada() == rutaElegida
            && rutaElegida.getZona() == zonaCentro,
            "Seleccion de ruta asociada a la zona"
        );

        // Prueba 6: coordinar envio asignando zona, ruta y donaciones
        Donacion donacion = new Donacion(10, LocalDate.now(), "Disponible");
        donacion.agregarItem(new Item(401, "Aceite"));
        donacion.agregarItem(new Item(402, "Azucar"));

        Envio envio = new Envio(5001, "Programado", LocalDate.now());
        envio.agregarDonacion(donacion);

        coordinador.coordinarEnvio(envio);

        verificar(
            envio.getZona() == zonaCentro
            && envio.getRuta() == rutaElegida
            && envio.getDonaciones().size() == 1
            && coordinador.getEnviosCoordinados().contains(envio),
            "Coordinacion de envio vincula zona, ruta y donaciones"
        );

        // Prueba 7: validacion de datos invalidos en Zona y Ruta
        try {
            new Zona("0,0", -1.0, "Zona invalida");
            verificar(false, "Rechazo de zona con area negativa");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de zona con area negativa");
        }

        try {
            new Ruta("0,0", -5.0, 10.0);
            verificar(false, "Rechazo de ruta con tiempo negativo");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de ruta con tiempo negativo");
        }
	verificar(
    	rutaElegida.getTrayectoria() != null
    	&& !rutaElegida.getTrayectoria().isBlank(),
    	"Ruta mantiene atributo trayectoria"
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
