public class Zona {

    private String coord;
    private double area;
    private String nombre;

    public Zona(String coord, double area, String nombre) {
        this.coord = coord;
        this.area = area;
        this.nombre = nombre;
    }

    public String getCoord() {
        return coord;
    }

    public double getArea() {
        return area;
    }

    public String getNombre() {
        return nombre;
    }
}
