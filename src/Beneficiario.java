import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Beneficiario extends Usuario {

    private String direccion;
    private final Catalogo catalogo;
    private final List<Solicitud> solicitudes;
    private Solicitud solicitud;

    public Beneficiario(int id, String nombre, String contacto,
                        String direccion, Catalogo catalogo) {

        super(id, nombre, contacto);

        this.direccion = direccion;
        this.catalogo = Objects.requireNonNull(catalogo);
        this.solicitudes = new ArrayList<>();
        this.solicitud = null;
    }

    public String getDireccion() {
        return direccion;
    }

    public Catalogo getCatalogo() {
        return catalogo;
    }

    public string anadirItem(int numSerie, int cantidad) {

        Item item = catalogo.encontrarItem(numSerie);

        if (item == null) {
            throw new IllegalArgumentException("Item no encontrado");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        if (solicitud == null) {
            solicitud = new Solicitud();
            solicitudes.add(solicitud);
        }

        solicitud.anadirLineaSolicitud(item, cantidad);

        return item.nombre();
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public List<Solicitud> getSolicitudes() {
        return List.copyOf(solicitudes);
    }
}
