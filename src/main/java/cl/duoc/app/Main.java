package cl.duoc.app;

import cl.duoc.data.GestorDatos;
import cl.duoc.data.ManejoArchivos;
import cl.duoc.model.Cliente;
import cl.duoc.model.PaqueteTuristico;
import cl.duoc.model.Persona;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        GestorDatos agencia = new GestorDatos();

        System.out.println("=== SISTEMA LLANQUIHUE TOUR ===");
        System.out.println("Cargando datos desde los archivos");


        ManejoArchivos.cargarTours("src/main/resources/tours.txt", agencia);
        ManejoArchivos.cargarClientes("src/main/resources/clientes.txt", agencia);


        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n-----------------------------");
            System.out.println("     MENU PRINCIPAL AGENCIA  ");
            System.out.println("-----------------------------");
            System.out.println("Seleccione una opción: ");
            System.out.println("1. Buscar un Cliente por RUT");
            System.out.println("2. Buscar un Paquete Turístico");
            System.out.println("3. Salir del sistema");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el RUT del cliente a buscar: ");
                    String rut = teclado.nextLine();
                    Cliente clienteEncontrado = agencia.buscarCliente(rut);
                    if (clienteEncontrado != null) {
                        System.out.println("\n[CLIENTE ENCONTRADO]:");
                        System.out.println(clienteEncontrado.toString());
                    } else {
                        System.out.println("\nError: El cliente con RUT " + rut + " no existe.");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el código del tour a buscar: ");
                    String codigo = teclado.nextLine();
                    PaqueteTuristico tourEncontrado = agencia.buscarTour(codigo);
                    if (tourEncontrado != null) {
                        System.out.println("\n[PAQUETE ENCONTRADO]:");
                        System.out.println(tourEncontrado.toString());
                    } else {
                        System.out.println("\nError: El tour con código " + codigo + " no existe.");
                    }
                    break;

                case 3:
                    System.out.println("Cerrando sesión en Llanquihue Tour. Hasta pronto!!");
                    break;

                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

        } while (opcion != 3);

        teclado.close();
    }
}
