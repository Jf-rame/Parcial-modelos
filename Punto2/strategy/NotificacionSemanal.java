package Punto2.strategy;

import java.util.ArrayList;
import java.util.List;

public class NotificacionSemanal implements TiempoNotificacionStrategy {

    private List<String> mensajesPendientes = new ArrayList<>();

    @Override
    public void procesarNotificacion(String mensaje, String destinatario) {
        mensajesPendientes.add(mensaje);
        System.out.println("Guardado para resumen semanal de " + destinatario + ": " + mensaje);
    }

    public void enviarResumen(String destinatario) {
        if (mensajesPendientes.isEmpty()) {
            System.out.println("No hay notificaciones semanales pendientes para " + destinatario);
            return;
        }
        System.out.println("Enviando resumen semanal a " + destinatario + ":");
        for (String msg : mensajesPendientes) {
            System.out.println("  - " + msg);
        }
        mensajesPendientes.clear();
    }
}