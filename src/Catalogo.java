import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Catalogo {

    private final List<Item> items;

    public Catalogo() {
        this.items = new ArrayList<>();
    }

    public Catalogo(List<Item> itemsIniciales) {
        this.items = new ArrayList<>();
        if (itemsIniciales != null) {
            for (Item item : itemsIniciales) {
                agregarItem(item);
            }
        }
    }

    public boolean agregarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("El item no puede ser nulo");
        }
        if (encontrarItem(item.getNumSerie()) != null) {
            return false;
        }
        items.add(item);
        return true;
    }

    public Item encontrarItem(int numSerie) {
        for (Item item : items) {
            if (item.getNumSerie() == numSerie) {
                return item;
            }
        }
        return null;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }
}
