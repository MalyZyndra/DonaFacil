public class Item_Solicitud {

    private Item item;
    private int cantidad;

    public Item_Solicitud(Item item, int cantidad) {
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
