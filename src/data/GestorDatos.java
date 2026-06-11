package data;

import model.Servicio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase encargada de leer los datos desde un archivo de texto
 * 
 */
public class GestorDatos {

    /**
     * Método que recibe la ruta del archivo y retorna una lista de servicios
     * @param rutaArchivo
     * @return 
     */
    public ArrayList<Servicio> cargaDeServicios(String rutaArchivo) {

        /**
         * Lista dinámica donde se almacenarán los servicios
         */ 
        ArrayList<Servicio> listaServicios = new ArrayList<>();

        try {
            /**
             * Se abre el archivo para lectura
             */
            BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo));

            String linea;
            /**
             * Se lee el archivo línea por línea
             */
            while ((linea = lector.readLine()) != null) {

                /**
                 * Se separa la línea usando punto y coma (;)
                 */
                String[] partes = linea.split(";");

                // Se valida que la línea tenga 3 datos
                if (partes.length == 3) {

                    // Se convierten los datos al tipo correspondiente
                    String nombre = partes[0];
                    String ubicacion = partes[1];
                    int valor = Integer.parseInt(partes[2]);

                    /**
                     * Se crea un objeto Servicio con los datos leídos
                     */
                    Servicio servicio = new Servicio(nombre,ubicacion,valor);

                    /**
                     * Se agrega el objeto a la lista
                     */
                    listaServicios.add(servicio);
                }
            }
            lector.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        /**
         * Se retorna la lista con los servicios cargados
         */
        return listaServicios;
    }
}