public class Ruta {

    private String trayectoria;
    private double tiempoEstimado;
    private double distancia;

    public Ruta(String trayectoria, double tiempoEstimado,
                double distancia) {

        if (tiempoEstimado < 0) {
            throw new IllegalArgumentException(
                "El tiempo estimado no puede ser negativo"
            );
        }

        if (distancia < 0) {
            throw new IllegalArgumentException(
                "La distancia no puede ser negativa"
            );
        }

        this.trayectoria = trayectoria;
        this.tiempoEstimado = tiempoEstimado;
        this.distancia = distancia;
    }

    public String getTrayectoria() {
        return trayectoria;
    }

    public double getTiempoEstimado() {
        return tiempoEstimado;
    }

    public double getDistancia() {
        return distancia;
    }
}
