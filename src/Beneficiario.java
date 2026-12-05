import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Beneficiario extends Usuario {

    private String direccion;
    private final Catalogo catalogo;
    private final List<Solicitud> solicitudes;

    public Beneficiario(int id, String nombre, String contacto,
                        String direccion, Catalogo catalogo) {

        super(id, nombre, contacto);

        this.direccion = direccion;
        this.catalogo = Objects.requireNonNull(catalogo);
        this.solicitudes = new ArrayList<>();
    }

    public String getDireccion() {
        return direccion;
    }

    public Catalogo getCatalogo() {
        return catalogo;
    }

    public String anadirItem(int numSerie, int cantidad) {

        Item item = catalogo.encontrarItem(numSerie);

        if (item == null) {
            throw new IllegalArgumentException("Item no encontrado");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        if (solicitudes.isEmpty()) {
            solicitudes.add(new Solicitud());
        }

        Solicitud solicitud = getSolicitud();

        return solicitud.anadirLineaSolicitud(item, cantidad);
    }

    public Solicitud getSolicitud() {

        if (solicitudes.isEmpty()) {
            return null;
        }

        return solicitudes.get(solicitudes.size() - 1);
    }

    public List<Solicitud> getSolicitudes() {
        return List.copyOf(solicitudes);
    }
}
