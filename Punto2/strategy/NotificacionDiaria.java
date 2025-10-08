package Punto2.strategy;

import java.util.ArrayList;
import java.util.List;

public class NotificacionDiaria implements TiempoNotificacionStrategy {

    private List<String> mensajesPendientes = new ArrayList<>();

    public void procesarNotificacion(String mensaje, String destinatario) {
        mensajesPendientes.add(mensaje);
        System.out.println("Se agregó al resumen diario de " + destinatario + ": " + mensaje);
    }

    public void enviarResumen(String destinatario) {
        if (mensajesPendientes.isEmpty()) {
            System.out.println("No hay notificaciones pendientes para " + destinatario);
            return;
        }
        System.out.println("Enviando resumen diario a " + destinatario + ":");
        for (String msg : mensajesPendientes) {
            System.out.println(msg);
        }
        mensajesPendientes.clear();
    }
}