import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== DONAFACIL ===");
        System.out.println();
        System.out.println("=== CREACION DE SOLICITUD ===");

	// Crear catalogo de items disponibles
	Catalogo catalogo = new Catalogo();

	catalogo.agregarItem(new Item(101, "Arroz"));
	catalogo.agregarItem(new Item(102, "Leche"));
	catalogo.agregarItem(new Item(103, "Fideos"));

        // Crear beneficiario
        Beneficiario beneficiario = new Beneficiario(
    	1,
    	"Beneficiario de prueba",
    	"beneficiario@ejemplo.com",
    	"Concepcion",
    	catalogo
	);
        // Añadir items a la solicitud
        Solicitud solicitud = beneficiario.añadirItem(101, 5);

        beneficiario.añadirItem(102, 3);
        beneficiario.añadirItem(103, 2);

        // Mostrar informacion de la solicitud
        System.out.println();
        System.out.println("Beneficiario: " + beneficiario.getNombre());
        System.out.println("ID solicitud: " + solicitud.getId());
        System.out.println("Fecha: " + solicitud.getFecha());
        System.out.println("Estado: " + solicitud.getEstado());

        System.out.println();
        System.out.println("Items solicitados:");

        for (Item_Solicitud linea : solicitud.getLineasSolicitud()) {

            System.out.println(
                "- " + linea.getItem().nombre()
                + ": " + linea.getCantidad() + " unidades"
            );
        }

        System.out.println();
        System.out.println("Cantidad total: " + solicitud.getCantidad());
	        System.out.println();
        System.out.println("=== PROMEDIO DE ITEMS POR DONACION ===");

        // Crear donaciones
        Donacion donacion1 = new Donacion(
            1, LocalDate.now(), "Disponible", 2
        );

        Donacion donacion2 = new Donacion(
            2, LocalDate.now(), "Disponible", 3
        );

        Donacion donacion3 = new Donacion(
            3, LocalDate.now(), "Disponible", 1
        );

        // Asociar items a las donaciones
        donacion1.agregarItem(catalogo.encontrarItem(101));
        donacion1.agregarItem(catalogo.encontrarItem(102));

        donacion2.agregarItem(catalogo.encontrarItem(101));
        donacion2.agregarItem(catalogo.encontrarItem(102));
        donacion2.agregarItem(catalogo.encontrarItem(103));

        donacion3.agregarItem(catalogo.encontrarItem(103));

        // Crear manejador de donaciones
        ManejadorDonaciones manejador = new ManejadorDonaciones();

        manejador.agregarDonacion(donacion1);
        manejador.agregarDonacion(donacion2);
        manejador.agregarDonacion(donacion3);

        // Mostrar cantidad de items por donacion
        System.out.println("Donacion 1: "
            + donacion1.cantidadItemsdonacion() + " items");

        System.out.println("Donacion 2: "
            + donacion2.cantidadItemsdonacion() + " items");

        System.out.println("Donacion 3: "
            + donacion3.cantidadItemsdonacion() + " items");

        // Calcular y mostrar promedio
        System.out.println("Promedio de items: "
            + manejador.promedioItems());
    }
}
