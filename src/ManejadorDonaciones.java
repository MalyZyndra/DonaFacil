import java.util.ArrayList;
import java.util.List;

public class ManejadorDonaciones {

    private List<Donacion> donaciones = new ArrayList<>();

    public void agregarDonacion(Donacion donacion) {
        donaciones.add(donacion);
    }

    public double promedioItems() {

        if (donaciones.isEmpty()) {
            return 0.0;
        }

        int totalItems = 0;
        int cantidadDonaciones = 0;

        for (Donacion donacion : donaciones) {

            totalItems += donacion.cantidadItemsdonacion();
            cantidadDonaciones++;
        }

        return (double) totalItems / cantidadDonaciones;
    }
}
