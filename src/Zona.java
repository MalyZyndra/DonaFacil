public class Zona {

    private String coord;
    private double area;
    private String nombre;

    public Zona(String coord, double area, String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la zona es obligatorio");
        }
        if (area < 0) {
            throw new IllegalArgumentException("El area no puede ser negativa");
        }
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
