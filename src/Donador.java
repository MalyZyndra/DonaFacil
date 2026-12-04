import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Donador extends Usuario {

    private String direccion;
    private final List<Donacion> donaciones;

    public Donador(int id, String nombre, String contacto,
                   String direccion) {
        super(id, nombre, contacto);
        this.direccion = direccion;
        this.donaciones = new ArrayList<>();
    }

    public String getDireccion() {
        return direccion;
    }

    public void agregarDonacion(Donacion donacion) {
        if (donacion == null) {
            throw new IllegalArgumentException("La donacion no puede ser nula");
        }
        donaciones.add(donacion);
    }

    public List<Donacion> getDonaciones() {
        return Collections.unmodifiableList(donaciones);
    }

    public double promedioItems() {
        if (donaciones.isEmpty()) {
            return 0.0;
        }

        int totalItems = 0;
        for (Donacion donacion : donaciones) {
            totalItems += donacion.cantidadItemsdonacion();
        }

        return (double) totalItems / donaciones.size();
    }
}