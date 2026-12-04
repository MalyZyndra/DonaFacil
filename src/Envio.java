import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Envio {

    private int codigoEnvio;
    private String estado;
    private LocalDate fecha;
    private Ruta ruta;
    private Zona zona;
    private final List<Donacion> donaciones;

    public Envio(int codigoEnvio, String estado, LocalDate fecha) {
        this.codigoEnvio = codigoEnvio;
        this.estado = estado;
        this.fecha = fecha;
        this.donaciones = new ArrayList<>();
    }

    public int getCodigoEnvio() {
        return codigoEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Ruta getRuta() {
        return ruta;
    }

    public void setRuta(Ruta ruta) {
        this.ruta = ruta;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }

    public void agregarDonacion(Donacion donacion) {
    if (donacion == null) {
        throw new IllegalArgumentException(
            "La donacion no puede ser nula"
        );
    }

    if (!donaciones.contains(donacion)) {
        donaciones.add(donacion);
    }
    }

    public List<Donacion> getDonaciones() {
        return Collections.unmodifiableList(donaciones);
    }
}
