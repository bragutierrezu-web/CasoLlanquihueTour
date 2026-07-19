package cl.duoc.data;

import cl.duoc.model.Cliente;
import cl.duoc.model.Direccion;
import cl.duoc.model.PaqueteTuristico;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class ManejoArchivos {



        public static void cargarTours(String rutaArchivo, GestorDatos agencia) {
            File archivo = new File(rutaArchivo);


            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;

                while ((linea = br.readLine()) != null) {

                    String[] datos = linea.split(";");

                    double precio = Double.parseDouble(datos[3]);

                    PaqueteTuristico nuevoTour = new PaqueteTuristico(datos[0], datos[1], datos[2], precio, datos[4]);


                    agencia.registrarTour(nuevoTour);
                }
                System.out.println("Tours cargados desde el archivo con éxito!");

            } catch (Exception e) {
                System.out.println("Error al cargar el archivo de tours: " + e.getMessage());
            }
        }
    public static void cargarClientes(String rutaArchivo, GestorDatos agencia) {
        File archivo = new File(rutaArchivo);


        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                int edad = Integer.parseInt(datos[3]);
                int numeroHogar = Integer.parseInt(datos[8]);
                int cantidadViaje = Integer.parseInt(datos[10]);
                Direccion nuevaDireccion = new Direccion(datos[4],datos[5],datos[6],datos[7], numeroHogar);
                Cliente nuevoCliente = new Cliente(datos[0], datos[1], datos[2], edad , nuevaDireccion,datos[9], cantidadViaje, datos[11]);


                agencia.registrarCliente(nuevoCliente);
            }
            System.out.println("Clientes cargados desde el archivo con éxito!");

        } catch (Exception e) {
            System.out.println("Error al cargar el archivo de clientes: " + e.getMessage());
        }
    }

    }

