import java.util.ArrayList;
import java.util.List;

public class Item {

    private int numSerie;
    private String nombre;

    private static final List<Item> items = new ArrayList<>();

    public Item(int numSerie, String nombre) {
        this.numSerie = numSerie;
        this.nombre = nombre;
        items.add(this);
    }

    public int getNumSerie() {
        return numSerie;
    }

    public String nombre() {
        return nombre;
    }

    public static Item encontrarItem(int numSerie) {
        for (Item item : items) {
            if (item.getNumSerie() == numSerie) {
                return item;
            }
        }

        return null;
    }
}
