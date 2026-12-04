public class Item_Donacion {

    private final Item item;
    private final int cantidad;

    public Item_Donacion(Item item, int cantidad) {

        if (item == null) {
            throw new IllegalArgumentException("Item inexistente");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        this.item = item;
        this.cantidad = cantidad;
    }

    public Item getItem() {
        return item;
    }

    public int getCantidad() {
        return cantidad;
    }
}
