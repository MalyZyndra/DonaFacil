import java.util.ArrayList;
import java.util.List;

public class Donador extends Usuario {

    private String direccion;

    private final List<Item> items;
    private final List<Donacion> donaciones;

    public Donador(int id, String nombre, String contacto,
                   String direccion) {

        super(id, nombre, contacto);

        this.direccion = direccion;
        this.items = new ArrayList<>();
        this.donaciones = new ArrayList<>();
    }

    public String getDireccion() {
        return direccion;
    }

    public void agregarItem(Item item) {

        if (item == null) {
            throw new IllegalArgumentException("Item inexistente");
        }

        if (!items.contains(item)) {
            items.add(item);
        }
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }

    public void agregarDonacion(Donacion donacion) {

        if (donacion == null) {
            throw new IllegalArgumentException("Donacion inexistente");
        }

        if (donacion.getDonador() != null
                && donacion.getDonador() != this) {

            throw new IllegalArgumentException(
                "La donacion pertenece a otro donador"
            );
        }

        if (!donaciones.contains(donacion)) {

            donaciones.add(donacion);
            donacion.setDonador(this);
        }
    }

    public List<Donacion> getDonaciones() {
        return List.copyOf(donaciones);
    }

    public double promedioItems() {

        if (donaciones.isEmpty()) {
            return 0.0;
        }

        int totalItems = 0;

        for (Donacion donacion : donaciones) {
            totalItems += donacion.cantidadItemsDonacion();
        }

        return (double) totalItems / donaciones.size();
    }
}
