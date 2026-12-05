import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Solicitud {

    private int id;
    private LocalDate fecha;
    private String estado;

    private List<Item_Solicitud> lineasSolicitud;
    private List<Donacion> donaciones = new ArrayList<>();

    public Solicitud() {
        lineasSolicitud = new ArrayList<>();
    }

    public String anadirLineaSolicitud(Item item, int cantidad) {

        Item_Solicitud linea = new Item_Solicitud(item, cantidad);

        String nombre = item.nombre();

        lineasSolicitud.add(linea);

        return nombre;
    }
}
