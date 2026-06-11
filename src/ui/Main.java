package ui;
import data.GestorDatos;
import model.Servicio;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        /**
         * Ruta del archivo de texto
         */
        String rutaArchivo = "resources/tours.txt";

        /**
         * Se crea un objeto de la clase GestorDatos
         */
        GestorDatos gestor = new GestorDatos();

        /**
         * Se carga la lista de servicios desde el archivo
         */
        System.out.println("===== Listado de servicios =====");
        ArrayList<Servicio> servicios = gestor.cargaDeServicios(rutaArchivo);

        /**
         * Recorrer una lista de objetos
         */
        for (Servicio actividad : servicios) {
            System.out.println(actividad);
        }

        // Filtrar servicios por ubicacion
        System.out.println("\n===== Servicios en Frutillar =====");

        for (Servicio actividad : servicios) {
            if (actividad.getUbicacion().contains("Frutillar")) {
                System.out.println(actividad);
            }
        }

    }
}