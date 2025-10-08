package Punto1.observer;

// observador para Webmaster
public class WebMaster implements Observer {

    private String nombre;

    public WebMaster(String nombre) {
        this.nombre = nombre;
    }

    public void actualizar(String mensaje) {
        System.out.println("[Webmaster " + nombre + "] recibe notificación: " + mensaje);
    }
}