public class Beneficiario extends Usuario {

    private String direccion;
    private Solicitud solicitud;

    public Beneficiario(int id, String nombre, String contacto,
                        String direccion) {
        super(id, nombre, contacto);
        this.direccion = direccion;
        this.solicitud = null;
    }

    public String getDireccion() {
        return direccion;
    }

    public Solicitud añadirItem(int numSerie, int cantidad) {

        Item item = Item.encontrarItem(numSerie);

        if (item == null) {
            throw new IllegalArgumentException("Item no encontrado");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        if (solicitud == null) {
            solicitud = new Solicitud();
        }

        solicitud.añadirLineaSolicitud(item, cantidad);

        return solicitud;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }
}
