import java.util.ArrayList;
import java.util.List;

public class Donador extends Usuario {

    private String direccion;
    private List<Item> items = new ArrayList<>();
    private List<Donacion> donaciones = new ArrayList<>();

    public double promedioItems() {

        int total = 0;

        for (Donacion donacion : donaciones) {
            total += donacion.cantidadItemsDonacion();
        }

        return (double) total / donaciones.size();
    }
}
