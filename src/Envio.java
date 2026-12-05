import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Envio {

    private int codigoEnvio;
    private String estado;
    private LocalDate fecha;

    private Ruta ruta;
    private Zona zona;
    private List<Donacion> donaciones = new ArrayList<>();
}
