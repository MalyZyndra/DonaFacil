import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Crear catalogo e items
        Catalogo catalogo = new Catalogo();

        Item arroz = new Item(101, "Arroz");
        Item leche = new Item(102, "Leche");
        Item fideos = new Item(103, "Fideos");

        catalogo.agregarItem(arroz);
        catalogo.agregarItem(leche);
        catalogo.agregarItem(fideos);

        // Demostracion 1: Creacion de solicitud
        System.out.println("=== CREACION DE SOLICITUD ===");

        Beneficiario beneficiario = new Beneficiario(
            1, "Juan", "juan@correo.cl",
            "Concepcion", catalogo
        );

        System.out.println(
            "Item añadido: " + beneficiario.anadirItem(101, 5)
        );

        System.out.println(
            "Item añadido: " + beneficiario.anadirItem(102, 3)
        );

        System.out.println(
            "Item añadido: " + beneficiario.anadirItem(103, 2)
        );

        Solicitud solicitud = beneficiario.getSolicitud();

        System.out.println("Beneficiario: " + beneficiario.getNombre());
        System.out.println("Solicitud ID: " + solicitud.getId());
        System.out.println("Fecha: " + solicitud.getFecha());
        System.out.println("Estado: " + solicitud.getEstado());

        System.out.println("\nItems solicitados:");

        for (Item_Solicitud linea : solicitud.getLineasSolicitud()) {
            System.out.println(
                linea.getItem().nombre() + ": " + linea.getCantidad()
            );
        }

        System.out.println(
            "Cantidad total: " + solicitud.getCantidad()
        );

        // Demostracion 2: Promedio de items
        System.out.println("\n=== PROMEDIO DE ITEMS POR DONACION ===");

        Donador donador = new Donador(
            2, "Pedro", "pedro@correo.cl", "Concepcion"
        );

        Donacion d1 = new Donacion(
            1, LocalDate.now(), "Registrada"
        );

        Donacion d2 = new Donacion(
            2, LocalDate.now(), "Registrada"
        );

        Donacion d3 = new Donacion(
            3, LocalDate.now(), "Registrada"
        );

        d1.agregarItem(arroz);
        d1.agregarItem(leche);

        d2.agregarItem(arroz);
        d2.agregarItem(leche);
        d2.agregarItem(fideos);

        d3.agregarItem(fideos);

        donador.agregarDonacion(d1);
        donador.agregarDonacion(d2);
        donador.agregarDonacion(d3);

        System.out.println("Donador: " + donador.getNombre());

        for (Donacion donacion : donador.getDonaciones()) {
            System.out.println(
                "Donacion " + donacion.getCodigoDonacion()
                + ": " + donacion.cantidadItemsDonacion()
                + " items"
            );
        }

        System.out.println(
            "Promedio de items: " + donador.promedioItems()
        );
    }
}
