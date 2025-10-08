package Punto2.strategy;

public class NotificacionInmediata implements TiempoNotificacionStrategy {

    public void procesarNotificacion(String mensaje, String destinatario) {
        System.out.println("Notificación inmediata para " + destinatario + ": " + mensaje);
    }
}
