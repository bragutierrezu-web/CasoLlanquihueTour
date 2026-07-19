package cl.duoc.model;

public class PaqueteTuristico {
    private String nombreTour;
    private String destino;
    private String horario;
    private double precio;
    private String codigo;

    public PaqueteTuristico(String nombreTour, String destino, String horario, double precio, String codigo) {
        this.nombreTour = nombreTour;
        this.destino = destino;
        this.horario = horario;
        this.precio = precio;
        this.codigo = codigo;
    }

    public String getNombreTour() {
        return nombreTour;
    }

    public void setNombreTour(String nombreTour) {
        this.nombreTour = nombreTour;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public String toString() {
        return "  PaqueteTuristico:---------" +
                "  Nombre del Tour: " + nombreTour + '\'' +
                "  Destino: " + destino + '\'' +
                "  Horario: " + horario + '\'' +
                "  Precio: " + precio +
                "  Codigo: " + codigo + '\'' ;
    }
}
