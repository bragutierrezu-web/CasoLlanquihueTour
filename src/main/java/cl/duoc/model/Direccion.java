package cl.duoc.model;

public class Direccion {

    private String region;
    private String ciudad;
    private String comuna;
    private String calle;
    private int numeroHogar;

    public Direccion(String region, String ciudad, String comuna, String calle, int numeroHogar) {
        this.region = region;
        this.ciudad = ciudad;
        this.comuna = comuna;
        this.calle = calle;
        this.numeroHogar = numeroHogar;
    }

    public String getRegion() {
        return region;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getComuna() {
        return comuna;
    }

    public String getCalle() {
        return calle;
    }

    public int getNumeroHogar() {
        return numeroHogar;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public void setNumeroHogar(int numeroHogar) {
        this.numeroHogar = numeroHogar;
    }

    @Override
    public String toString() {
        return "Direccion:---------" +
                "Region: " + region + '\'' +
                "Ciudad: " + ciudad + '\'' +
                "Comuna: " + comuna + '\'' +
                "Calle: " + calle + '\'' +
                "Numero de Hogar; " + numeroHogar;
    }
}
