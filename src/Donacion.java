import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Donacion {

    private int codigoDonacion;
    private LocalDate fecha;
    private String estado;
    private int cantidad;

    private final List<Item> items = new ArrayList<>();

    public Donacion(int codigoDonacion, LocalDate fecha,
                    String estado, int cantidad) {

        this.codigoDonacion = codigoDonacion;
        this.fecha = fecha;
        this.estado = estado;
        this.cantidad = cantidad;
    }

    public int getCodigoDonacion() {
        return codigoDonacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void agregarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("El item no puede ser nulo");
        }
        items.add(item);
    }

    public int totalItems() {
        return items.size();
    }

    public int cantidadItemsDonacion() {
        return totalItems();
    }

    public int cantidadItemsdonacion() {
        return totalItems();
    }
}