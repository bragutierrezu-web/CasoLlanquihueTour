package cl.duoc.model;

import java.time.LocalDate;

public class Reserva {

    private String codigoReserva;
    private Cliente cliente;
    private PaqueteTuristico tour;
    private GuiaTuristico guiaTuristico;
    private String fechaTour;
    private int cantidadPasajeros;
    private String estado;

    public Reserva(String codigoReserva, Cliente cliente, PaqueteTuristico tour, GuiaTuristico guiaTuristico, String fechaTour, int cantidadPasajeros, String estado) {
        this.codigoReserva = codigoReserva;
        this.cliente = cliente;
        this.tour = tour;
        this.guiaTuristico = guiaTuristico;
        this.fechaTour = fechaTour;
        this.cantidadPasajeros = cantidadPasajeros;
        this.estado = estado;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public PaqueteTuristico getPaqueteTuristico() {
        return tour;
    }

    public void setPaqueteTuristico(PaqueteTuristico paqueteTuristico) {
        this.tour = paqueteTuristico;
    }

    public GuiaTuristico getGuiaTuristico() {
        return guiaTuristico;
    }

    public void setGuiaTuristico(GuiaTuristico tour) {
        this.guiaTuristico = tour;
    }

    public String getFechaTour() {
        return fechaTour;
    }

    public void setFechaTour(String fechaTour) {
        this.fechaTour = fechaTour;
    }

    public int getCantidadPasajeros() {
        return cantidadPasajeros;
    }

    public void setCantidadPasajeros(int cantidadPasajeros) {
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Reserva:---------" +
                "Codigo de Reserva: " + codigoReserva + '\'' +
                "Cliente: " + cliente +
                "Paquete Turistico: " + tour +
                "Guia Turistico=" + guiaTuristico +
                "Fecha del Tour:" + fechaTour + '\'' +
                "Cantidad de Pasajeros:" + cantidadPasajeros +
                "Estado:'" + estado + '\'';
    }
}
