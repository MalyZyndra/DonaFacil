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
            1, LocalDate.now(), "Disponible"
        );

        Donacion d2 = new Donacion(
            2, LocalDate.now(), "Disponible"
        );

        Donacion d3 = new Donacion(
            3, LocalDate.now(), "Disponible"
        );

        d1.agregarItem(arroz, 5);
        d1.agregarItem(leche, 3);

        d2.agregarItem(arroz, 2);
        d2.agregarItem(leche, 4);
        d2.agregarItem(fideos, 1);

        d3.agregarItem(fideos, 6);

        verificar(
            d1.cantidadItemsDonacion() == 2,
            "Cantidad de items de una donacion"
        );

        verificar(
            d1.getCantidad() == 8,
            "Cantidad total de unidades donadas"
        );

        verificar(
            d1.getLineasDonacion().get(0).getItem() == arroz
            && d1.getLineasDonacion().get(0).getCantidad() == 5,
            "Item_Donacion mantiene item y cantidad"
        );

        Donador donador = new Donador(
            1, "Donador de prueba",
            "donador@ejemplo.com", "Concepcion"
        );

        verificar(
            donador.promedioItems() == 0.0,
            "Promedio sin donaciones"
        );

        donador.agregarDonacion(d1);

        verificar(
            donador.promedioItems() == 2.0,
            "Promedio con una donacion"
        );

        donador.agregarDonacion(d2);

        verificar(
            donador.promedioItems() == 2.5,
            "Promedio con resultado decimal"
        );

        donador.agregarDonacion(d3);

        verificar(
            donador.promedioItems() == 2.0,
            "Promedio con tres donaciones"
        );

        verificar(
            donador.getDonaciones().contains(d1)
            && d1.getDonador() == donador,
            "Asociacion bidireccional Donador-Donacion"
        );

        donador.agregarDonacion(d1);

        verificar(
            donador.getDonaciones().size() == 3,
            "No se duplican donaciones"
        );

        donador.agregarItem(arroz);

        verificar(
            donador.getItems().contains(arroz),
            "Donador mantiene sus items"
        );

        try {
            d1.agregarItem(arroz, -1);
            verificar(false, "Rechazo de cantidad negativa");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de cantidad negativa");
        }

        try {
            d1.agregarItem(arroz, 0);
            verificar(false, "Rechazo de cantidad cero");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de cantidad cero");
        }

        try {
            d1.agregarItem(null, 1);
            verificar(false, "Rechazo de item nulo");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de item nulo");
        }

        verificar(
            d1.getCantidad() == 8
            && d1.getLineasDonacion().size() == 2,
            "Operaciones invalidas no modifican la donacion"
        );

        Donador otro = new Donador(
            2, "Otro donador", "contacto", "Hualpen"
        );

        try {
            otro.agregarDonacion(d1);
            verificar(false, "Rechazo de donacion de otro donador");
        } catch (IllegalArgumentException e) {
            verificar(true, "Rechazo de donacion de otro donador");
        }

        System.out.println();
        System.out.println("Aprobadas: " + aprobadas);
        System.out.println("Fallidas: " + fallidas);

        if (fallidas > 0) {
            System.exit(1);
        }
    }
}
