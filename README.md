# Caso Llanquihue Tour 

Este proyecto consiste en un programa de software modular desarrollado en Java utilizando las bases de Programación Orientada a Objetos. El sistema automatiza las operaciones de la agencia de turismo Llanquihue Tour, resolviendo problemáticas de almacenamiento duplicado, gestión de reservas tanto de clientes como los Tours.

# Arquitectura del Proyecto (Estructura de Paquetes)
Siguiendo los requerimientos de diseño limpio, el código se encuentra organizado de forma modular en los siguientes paquetes bajo cl.duoc:

*   cl.duoc.app: Contiene la clase Main que controla el flujo del menú por consola.
*     cl.duoc.app.Main: contiene el main para ejecutar el programa por consola.
*   cl.duoc.data: Contiene las clases ManejoArchivos y GestorDatos encargadas del motor del programa para gestionar ordenadamente el programa, incluye la creacion del archivo txt.
*     cl.duoc.data.GestorDatos: Contiene los private Arraylist para crear listas, registrar y buscar tanto clientes como Tours.
*     cl.duoc.data.ManejoArchivos: Contiene la creacion del archivo txt.
* cl.duoc.Interfaces: Contiene la interfaz Registrable.
*   cl.duoc.model: Define las clases del dominio y entidades del sistema (Persona, Cliente, GuiaTuristico, PaqueteTuristico, Reserva, Direccion).
*     cl.duoc.Cliente: Subclase con atributos de cliente y herencia de Persona.
*     cl.duoc.Direccion: sub clase con composicion y atributos de direccion.
*     cl.duoc.GuiaTuristico: sub clase con atributos de 
*     cl.duoc.PaqueteTuristico: sub clase con atributos de Tour.
*     cl.duoc.Persona: Clase padre con atributos e interfaz,con atributos de Persona.
*     cl.duoc.Reserva: Clase que contiene composicion de cliente, paquete turistico y guia turistico,
src.main.resources.clientes.txt: Contiene el archivo txt de Clientes.
src.main.resources.tours.txt: Contiene el archivo txt de Tours.

##  Ejecución del Sistema
El programa inicia con una carga de datos desde los archivos de texto y despliega un menú interactivo controlado por teclado (Scanner) que permite:
1. Buscar un Cliente por su RUT de forma instantánea.
2. Buscar un Paquete Turístico por su numero de tour.
3. Salir del software asegurando el cierre seguro del entorno.
