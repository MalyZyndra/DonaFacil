import java.time.LocalDate;

public class PruebasDonaciones {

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

        System.out.println("=== PRUEBAS DE DONACIONES ===");

        Item arroz = new Item(201, "Arroz");
        Item leche = new Item(202, "Leche");
        Item fideos = new Item(203, "Fideos");

        Donacion d1 = new Donacion(
            1, LocalDate.now(), "Disponible", 2
        );

        Donacion d2 = new Donacion(
            2, LocalDate.now(), "Disponible", 3
        );

        Donacion d3 = new Donacion(
            3, LocalDate.now(), "Disponible", 1
        );

        d1.agregarItem(arroz);
        d1.agregarItem(leche);

        d2.agregarItem(arroz);
        d2.agregarItem(leche);
        d2.agregarItem(fideos);

        d3.agregarItem(fideos);

        // Prueba 1: cantidad de items
        verificar(
            d1.cantidadItemsdonacion() == 2,
            "Cantidad de items de una donacion"
        );

        ManejadorDonaciones manejador =
            new ManejadorDonaciones();

        // Prueba 2: ausencia de donaciones
        verificar(
            manejador.promedioItems() == 0.0,
            "Promedio sin donaciones"
        );

        // Prueba 3: una sola donacion
        manejador.agregarDonacion(d1);

        verificar(
            manejador.promedioItems() == 2.0,
            "Promedio con una donacion"
        );

        // Prueba 4: promedio decimal
        manejador.agregarDonacion(d2);

        verificar(
            manejador.promedioItems() == 2.5,
            "Promedio con resultado decimal"
        );

        // Prueba 5: multiples donaciones
        manejador.agregarDonacion(d3);

        verificar(
            manejador.promedioItems() == 2.0,
            "Promedio con tres donaciones"
        );

        // Pruebas de Donador.promedioItems()
        Donador donador = new Donador(
            1, "Donador de prueba", "donador@ejemplo.com", "Concepcion"
        );

        verificar(
            donador.promedioItems() == 0.0,
            "Donador sin donaciones tiene promedio 0.0"
        );

        donador.agregarDonacion(d1);

        verificar(
            donador.promedioItems() == 2.0,
            "Donador con una donacion tiene promedio 2.0"
        );

        donador.agregarDonacion(d2);
        donador.agregarDonacion(d3);

        verificar(
            donador.promedioItems() == 2.0,
            "Donador con tres donaciones tiene promedio 2.0"
        );

        System.out.println();
        System.out.println("Aprobadas: " + aprobadas);
        System.out.println("Fallidas: " + fallidas);

        if (fallidas > 0) {
            System.exit(1);
        }
    }
}