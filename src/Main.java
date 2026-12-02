public class Main {

    public static void main(String[] args) {

        System.out.println("=== DONAFACIL ===");
        System.out.println();
        System.out.println("=== CREACION DE SOLICITUD ===");

        // Crear items disponibles
        new Item(101, "Arroz");
        new Item(102, "Leche");
        new Item(103, "Fideos");

        // Crear beneficiario
        Beneficiario beneficiario = new Beneficiario(
            1,
            "Beneficiario de prueba",
            "beneficiario@ejemplo.com",
            "Concepcion"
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
    }
}
