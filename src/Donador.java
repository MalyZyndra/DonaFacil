public class Donador extends Usuario {

    private String direccion;

    public Donador(int id, String nombre, String contacto,
                   String direccion) {
        super(id, nombre, contacto);
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }
}
