package Punto1.observer;

// observador para Community Manager
public class CommunityManager implements Observer {

    private String nombre;

    public CommunityManager(String nombre) {
        this.nombre = nombre;
    }

    public void actualizar(String mensaje) {
        System.out.println("[Community Manager " + nombre + "] recibe notificación: " + mensaje);
    }
}