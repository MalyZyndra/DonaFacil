import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Donacion {

    private int codigoDonacion;
    private LocalDate fecha;
    private String estado;

    private Donador donador;

    private final List<Item_Donacion> lineasDonacion;

    public Donacion(int codigoDonacion, LocalDate fecha,
                    String estado) {

        this.codigoDonacion = codigoDonacion;
        this.fecha = fecha;
        this.estado = estado;
        this.lineasDonacion = new ArrayList<>();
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

    public Donador getDonador() {
        return donador;
    }

    void setDonador(Donador donador) {
        this.donador = donador;
    }

    public int getCantidad() {

        int total = 0;

        for (Item_Donacion linea : lineasDonacion) {
            total += linea.getCantidad();
        }

        return total;
    }

    public void agregarItem(Item item, int cantidad) {
        lineasDonacion.add(new Item_Donacion(item, cantidad));
    }

    public void agregarItem(Item item) {
        agregarItem(item, 1);
    }

    public List<Item_Donacion> getLineasDonacion() {
        return List.copyOf(lineasDonacion);
    }

    public List<Item> getItems() {

        List<Item> items = new ArrayList<>();

        for (Item_Donacion linea : lineasDonacion) {
            items.add(linea.getItem());
        }

        return List.copyOf(items);
    }

    public int totalItems() {
        return lineasDonacion.size();
    }

    public int cantidadItemsDonacion() {
        return totalItems();
    }
}
