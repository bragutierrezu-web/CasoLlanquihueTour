package cl.duoc.data;

import cl.duoc.Interface.Registrable;
import cl.duoc.model.Cliente;
import cl.duoc.model.GuiaTuristico;
import cl.duoc.model.PaqueteTuristico;
import cl.duoc.model.Reserva;

import java.util.ArrayList;

public class GestorDatos {

    private ArrayList<Cliente> listaClientes = new ArrayList<>();
    private ArrayList<PaqueteTuristico> listaTours = new ArrayList();
    private ArrayList<GuiaTuristico> listaGuias = new ArrayList<>();
    private ArrayList<Reserva> listaReservas = new ArrayList<>();

    public void GestorDatos(){



    }

public PaqueteTuristico buscarTour(String codigoBuscar) {
for(PaqueteTuristico tour : listaTours){
    if(tour.getCodigo().equals(codigoBuscar)) {
        return tour;

    }
}
  return null;
}
public void registrarTour(PaqueteTuristico nuevoTour){
        PaqueteTuristico tourExistente = buscarTour(nuevoTour.getCodigo());
        if(tourExistente != null){
            System.out.println(
                    "Error, ya existe un paquete turistico con el codigo" + nuevoTour.getCodigo());

            return;
        }
this.listaTours.add(nuevoTour);
    System.out.println("Paquete turistico  " + nuevoTour.getNombreTour() + " registrado con exito!!");
}

public Cliente buscarCliente(String rutBuscar){
        for(Cliente cliente : listaClientes){
            if(cliente.getRut().equals(rutBuscar)) {
                return cliente;

            }


        }

    return null;
}

public void registrarCliente(Cliente nuevoCliente){
        Cliente clienteExistente = buscarCliente(nuevoCliente.getRut());
        if(clienteExistente != null){
            System.out.println("Error, ya existe un cliente con el RUT" + nuevoCliente.getRut());
            return;

        }
        this.listaClientes.add(nuevoCliente);
  nuevoCliente.registrar();

    }
    public void registrarReservas(Reserva nuevaReserva){
        Cliente clienteExistente = buscarCliente(nuevaReserva.getCliente().getRut());
        if(clienteExistente == null){
            System.out.println("Error, no se puede hacer la reserva, el cliente no esta registrado!!");
            return;


        }
        PaqueteTuristico tourExistente = buscarTour(nuevaReserva.getPaqueteTuristico().getNombreTour());
        if(tourExistente == null){

            System.out.println("Error, no se pudo hacer la reserva, el paquete turistico no existe!!");
            return;

        }
        this.listaReservas.add(nuevaReserva);
        System.out.println("Reserva # " + nuevaReserva.getCodigoReserva() + "registrado con exito para " + clienteExistente.getNombre() + "!!!");

    }

    public void procesarYMostrarDatos(Registrable proceso) {

        proceso.mostrarDatos();

        if (proceso instanceof Cliente) {
            System.out.println("Es un Cliente. Aplicando reglas de fidelización.");
        } else if (proceso instanceof cl.duoc.model.GuiaTuristico) {
            System.out.println( "Es un Guía Turístico. Verificando asignación de rutas.");
        }
    }

}
