import java.util.ArrayList;
import java.util.List;

public class Coordinador extends Usuario {

    private String horario;
    private final List<Envio> enviosCoordinados;

    public Coordinador(int id, String nombre, String contacto,
                       String horario) {

        super(id, nombre, contacto);

        this.horario = horario;
        this.enviosCoordinados = new ArrayList<>();
    }

    public String getHorario() {
        return horario;
    }

    public void coordinarEnvio(Envio envio) {

        if (envio == null) {
            throw new IllegalArgumentException("Envio inexistente");
        }

        if (!enviosCoordinados.contains(envio)) {
            enviosCoordinados.add(envio);
        }
    }

    public List<Envio> getEnviosCoordinados() {
        return List.copyOf(enviosCoordinados);
    }
}
