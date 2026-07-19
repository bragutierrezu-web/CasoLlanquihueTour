package cl.duoc.model;

import cl.duoc.Interface.Registrable;

public class Persona implements Registrable {

    private String nombre;
    private String apellido;
    private String rut;
    private int edad;
    private Direccion direccion;


    public Persona(String nombre, String apellido, String rut, int edad, Direccion direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.edad = edad;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getRut() {
        return rut;
    }

    public int getEdad() {
        return edad;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
@Override
    public String toString() {
        return "Persona:-------" +
                "  Nombre: " + nombre + '\'' +
                "  Apellido: " + apellido + '\'' +
                "  Rut: " + rut + '\'' +
                "  Edad: " + edad + "  Direccion: " + direccion
                ;

    }

    @Override
    public void registrar(){
        System.out.println("Cliente" + getNombre() + "  " +  getApellido() + "registrado exitosamente!!");

    }
    public void mostrarDatos(){
        System.out.println("Datos del cliente:");
        System.out.println(toString());

    }


}
