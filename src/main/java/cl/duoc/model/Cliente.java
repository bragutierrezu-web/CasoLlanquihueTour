package cl.duoc.model;

public class Cliente extends Persona{
    private String tipoCliente;
    private int cantidadViajes;
    private String restriccionesMedicas;

    public Cliente(String nombre, String apellido, String rut, int edad, Direccion direccion, String tipoCliente, int cantidadViajes, String restriccionesMedicas) {
        super(nombre, apellido, rut, edad, direccion);
        this.tipoCliente = tipoCliente;
        this.cantidadViajes = cantidadViajes;
        this.restriccionesMedicas = restriccionesMedicas;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public int getCantidadViajes() {
        return cantidadViajes;
    }

    public void setCantidadViajes(int cantidadViajes) {
        this.cantidadViajes = cantidadViajes;
    }

    public String getRestriccionesMedicas() {
        return restriccionesMedicas;
    }

    public void setRestriccionesMedicas(String restriccionesMedicas) {
        this.restriccionesMedicas = restriccionesMedicas;
    }

    @Override
    public String toString() {

        return super.toString() + "Cliente:-------" +
                "Tipo de Cliente:  " + tipoCliente + '\'' +
                "  Cantidad de Viajes realizados: " + cantidadViajes +
                "  Restricciones Medicas: " + restriccionesMedicas ;
    }
}
