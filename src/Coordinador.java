public class Coordinador extends Usuario {

    private String horario;

    public Coordinador(int id, String nombre, String contacto,
                       String horario) {
        super(id, nombre, contacto);
        this.horario = horario;
    }

    public String getHorario() {
        return horario;
    }
}
