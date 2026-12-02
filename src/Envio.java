import java.time.LocalDate;

public class Envio {

    private int codigoEnvio;
    private String estado;
    private LocalDate fecha;

    public Envio(int codigoEnvio, String estado, LocalDate fecha) {
        this.codigoEnvio = codigoEnvio;
        this.estado = estado;
        this.fecha = fecha;
    }

    public int getCodigoEnvio() {
        return codigoEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
