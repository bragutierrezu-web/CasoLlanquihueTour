package cl.duoc.model;

public class GuiaTuristico extends Persona{

    private String idiomaEspecialidad;
    private String credencialSernatur;

    public GuiaTuristico(String nombre, String apellido, String rut, int edad, Direccion direccion, String idiomaEspecialidad, String credencialSernatur) {
        super(nombre, apellido, rut, edad, direccion);
        this.idiomaEspecialidad = idiomaEspecialidad;
        this.credencialSernatur = credencialSernatur;
    }

    public String getIdiomaEspecialidad() {
        return idiomaEspecialidad;
    }

    public void setIdiomaEspecialidad(String idiomaEspecialidad) {
        this.idiomaEspecialidad = idiomaEspecialidad;
    }

    public String getCredencialSernatur() {
        return credencialSernatur;
    }

    public void setCredencialSernatur(String credencialSernatur) {
        this.credencialSernatur = credencialSernatur;
    }

    @Override
    public String toString() {
        return super.toString() + "GuiaTuristico:--------" +
                "Idioma de Especialidad:" + idiomaEspecialidad + '\'' +
                "Credencial Sernatur='" + credencialSernatur + '\'' ;
    }
}
