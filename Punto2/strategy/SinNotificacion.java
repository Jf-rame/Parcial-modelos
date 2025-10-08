package Punto2.strategy;

public class SinNotificacion implements NotificacionStrategy {

    public void enviar(String mensaje, String destinatario) {
        System.out.println(" Usuario no desea recibir notificaciones.");
    }
}