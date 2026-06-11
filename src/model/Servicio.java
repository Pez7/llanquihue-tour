package model;

public class Servicio {
    /**
     * Atributos de la clase Servicio
     */
    private String nombre;
    private String ubicacion;
    private int valor;

    /**
     * Contructor de la clase Servicio
     * @param nombre corresponde al nombre del servicio
     * @param ubicacion corresponde donde se realiza el servicio
     * @param valor corresponde al valor por persona del servicio
     */
    public Servicio(String nombre, String ubicacion, int valor) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.valor = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }
    /**
     * Muestra el servicio compreto 
     * @return servicio formateada como texto
     */
    @Override
    public String toString() {
        return "\nNombre: "+nombre + "," +
               "\nUbicación: "+ubicacion+","+
               "\nValor: "+valor;
    }
    
}
