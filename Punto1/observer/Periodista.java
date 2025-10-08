package Punto1.observer;

// observador para Periodista
public class Periodista implements Observer {

    private String nombre;

    public Periodista(String nombre) {
        this.nombre = nombre;
    }

    public void actualizar(String mensaje) {
        System.out.println("[Periodista " + nombre + "] recibe notificación: " + mensaje);
    }
}