package Punto2.strategy;

public class EmailNotificacion implements NotificacionStrategy {

    public void enviar(String mensaje, String destinatario) {
        System.out.println("Enviando correo a " + destinatario + ": " + mensaje);
    }
}