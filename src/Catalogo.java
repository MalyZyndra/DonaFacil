import java.util.HashMap;
import java.util.Map;

public class Catalogo {

    private Map<Integer, Item> items = new HashMap<>();

    public Item encontrarItem(int numSerie) {
        return items.get(numSerie);
    }
}
