public class Ruta {

    private String trayectoria;
    private double tiempoEstimado;
    private double distancia;
    private Zona zona;

    public Ruta(String trayectoria, double tiempoEstimado,
                double distancia) {

        this(trayectoria, tiempoEstimado, distancia, null);
    }

    public Ruta(String trayectoria, double tiempoEstimado,
                double distancia, Zona zona) {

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
        this.zona = zona;
    }

    public String getTrayectoria() {
        return trayectoria;
    }

    public String getCoord() {
        return trayectoria;
    }

    public double getTiempoEstimado() {
        return tiempoEstimado;
    }

    public double getDistancia() {
        return distancia;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }
}
