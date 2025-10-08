package Punto2.strategy;

public class SMSNotificacion implements NotificacionStrategy {

    public void enviar(String mensaje, String destinatario) {
        System.out.println("Enviando SMS a " + destinatario + ": " + mensaje);
    }
}
