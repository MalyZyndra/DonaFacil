import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Donacion {

    private int codigoDonacion;
    private LocalDate fecha;
    private String estado;

    private List<Item_Donacion> lineasDonacion = new ArrayList<>();

    public int cantidadItemsDonacion() {
        return lineasDonacion.size();
    }
}
