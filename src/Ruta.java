public class Ruta {

    private String coord;
    private double tiempoEstimado;
    private double distancia;

    public Ruta(String coord, double tiempoEstimado,
                double distancia) {

        this.coord = coord;
        this.tiempoEstimado = tiempoEstimado;
        this.distancia = distancia;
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
}
