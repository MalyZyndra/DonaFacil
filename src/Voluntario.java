public class Voluntario extends Usuario {

    private String horario;

    public Voluntario(int id, String nombre, String contacto,
                      String horario) {
        super(id, nombre, contacto);
        this.horario = horario;
    }

    public String getHorario() {
        return horario;
    }
}
