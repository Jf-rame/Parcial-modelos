package Punto2.strategy;

public class PushNotificacion implements NotificacionStrategy {

    public void enviar(String mensaje, String destinatario) {
        System.out.println("Enviando notificación Push a " + destinatario + ": " + mensaje);
    }
}