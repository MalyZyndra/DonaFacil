import java.util.ArrayList;
import java.util.List;

public class Beneficiario extends Usuario {

    private String direccion;
    private Catalogo catalogo;
    private List<Solicitud> solicitudes = new ArrayList<>();

    public String anadirItem(int numSerie, int cantidad) {

        if (solicitudes.isEmpty()) {
            solicitudes.add(new Solicitud());
        }

        Solicitud solicitud = solicitudes.get(solicitudes.size() - 1);

        Item item = catalogo.encontrarItem(numSerie);

        return solicitud.anadirLineaSolicitud(item, cantidad);
    }
}
