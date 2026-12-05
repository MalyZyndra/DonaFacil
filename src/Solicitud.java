import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Solicitud {

    private static int siguienteId = 1;

    private int id;
    private LocalDate fecha;
    private String estado;

    private final List<Item_Solicitud> lineasSolicitud;
    private final List<Donacion> donaciones;
    private final List<Item> items;

    public Solicitud() {

        this.id = siguienteId++;
        this.fecha = LocalDate.now();
        this.estado = "Pendiente";

        this.lineasSolicitud = new ArrayList<>();
        this.donaciones = new ArrayList<>();
        this.items = new ArrayList<>();
    }

    public String anadirLineaSolicitud(Item item, int cantidad) {

        Item_Solicitud ls = new Item_Solicitud(item, cantidad);

        String nombre = item.nombre();

        lineasSolicitud.add(ls);

        return nombre;
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public int getCantidad() {

        int total = 0;

        for (Item_Solicitud linea : lineasSolicitud) {
            total += linea.getCantidad();
        }

        return total;
    }

    public List<Item_Solicitud> getLineasSolicitud() {
        return List.copyOf(lineasSolicitud);
    }

    public void agregarDonacion(Donacion donacion) {

        if (donacion == null) {
            throw new IllegalArgumentException(
                "Donacion inexistente"
            );
        }

        if (!donaciones.contains(donacion)) {
            donaciones.add(donacion);
        }
    }

    public List<Donacion> getDonaciones() {
        return List.copyOf(donaciones);
    }
}
