import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Coordinador extends Usuario {

    private String horario;
    private final List<Zona> zonasDisponibles;
    private Zona zonaSeleccionada;
    private Ruta rutaSeleccionada;
    private final List<Envio> enviosCoordinados;

    public Coordinador(int id, String nombre, String contacto,
                       String horario) {
        super(id, nombre, contacto);
        this.horario = horario;
        this.zonasDisponibles = new ArrayList<>();
        this.enviosCoordinados = new ArrayList<>();
    }

    public String getHorario() {
        return horario;
    }

    public void registrarZona(Zona zona) {
    if (zona == null) {
        throw new IllegalArgumentException(
            "La zona no puede ser nula"
        );
    }

    if (!zonasDisponibles.contains(zona)) {
        zonasDisponibles.add(zona);
    }
    }

    public List<Zona> verZonas() {
        return Collections.unmodifiableList(zonasDisponibles);
    }

    public void seleccionarZona(Zona zona) {
    if (zona == null || !zonasDisponibles.contains(zona)) {
        throw new IllegalArgumentException(
            "Zona no registrada o invalida"
        );
    }

    if (this.zonaSeleccionada != zona) {
        this.rutaSeleccionada = null;
    }

    this.zonaSeleccionada = zona;
    }

    public Zona getZonaSeleccionada() {
        return zonaSeleccionada;
    }

    public List<Ruta> calcularRutas(List<String> puntosCoordenadas) {
        if (zonaSeleccionada == null) {
            throw new IllegalStateException("Debe seleccionar una zona primero");
        }

        List<Ruta> rutas = new ArrayList<>();
        int cantidadPuntos = (puntosCoordenadas != null) ? puntosCoordenadas.size() : 0;
        String baseCoord = (zonaSeleccionada.getCoord() != null && !zonaSeleccionada.getCoord().isBlank())
                ? zonaSeleccionada.getCoord()
                : zonaSeleccionada.getNombre();

        double distanciaBase = Math.max(1.0, cantidadPuntos * 2.5);
        double tiempoBase = distanciaBase * 3.0;

        rutas.add(new Ruta(
            baseCoord + " -> Ruta Directa",
            tiempoBase,
            distanciaBase,
            zonaSeleccionada
        ));

        rutas.add(new Ruta(
            baseCoord + " -> Ruta Alternativa",
            tiempoBase * 1.15,
            distanciaBase * 1.1,
            zonaSeleccionada
        ));

        return rutas;
    }

    public void seleccionarRuta(Ruta ruta) {
    if (zonaSeleccionada == null) {
        throw new IllegalStateException(
            "Debe seleccionar una zona primero"
        );
    }

    if (ruta == null || ruta.getZona() != zonaSeleccionada) {
        throw new IllegalArgumentException(
            "Ruta incompatible con la zona seleccionada"
        );
    }

    this.rutaSeleccionada = ruta;
    }

    public Ruta getRutaSeleccionada() {
        return rutaSeleccionada;
    }

    public void coordinarEnvio(Envio envio) {
    if (envio == null) {
        throw new IllegalArgumentException(
            "El envio no puede ser nulo"
        );
    }

    if (zonaSeleccionada == null || rutaSeleccionada == null) {
        throw new IllegalStateException(
            "Debe seleccionar una zona y una ruta"
        );
    }

    if (rutaSeleccionada.getZona() != zonaSeleccionada) {
        throw new IllegalStateException(
            "La ruta no corresponde a la zona"
        );
    }

    if (enviosCoordinados.contains(envio)) {
        return;
    }

    if (envio.getDonaciones().isEmpty()) {
        throw new IllegalArgumentException(
            "El envio debe contener al menos una donacion"
        );
    }

    envio.setZona(zonaSeleccionada);
    envio.setRuta(rutaSeleccionada);

    enviosCoordinados.add(envio);
    }

    public List<Envio> getEnviosCoordinados() {
        return Collections.unmodifiableList(enviosCoordinados);
    }
}
