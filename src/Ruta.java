public class Ruta {

    private String coord;
    private double tiempoEstimado;
    private double distancia;
    private Zona zona;

    public Ruta(String coord, double tiempoEstimado, double distancia) {
        this(coord, tiempoEstimado, distancia, null);
    }

    public Ruta(String coord, double tiempoEstimado, double distancia, Zona zona) {
        if (tiempoEstimado < 0) {
            throw new IllegalArgumentException("El tiempo estimado no puede ser negativo");
        }
        if (distancia < 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa");
        }
        this.coord = coord;
        this.tiempoEstimado = tiempoEstimado;
        this.distancia = distancia;
        this.zona = zona;
    }

    public String getCoord() {
        return coord;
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