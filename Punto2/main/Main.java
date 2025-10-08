package Punto2.main;

import Punto2.strategy.EmailNotificacion;
import Punto2.strategy.NotificacionStrategy;
import Punto2.strategy.PushNotificacion;
import Punto2.strategy.SMSNotificacion;
import Punto2.strategy.SinNotificacion;
import Punto2.strategy.TiempoNotificacionStrategy;
import Punto2.usuario.GestorNotificaciones;
import Punto2.usuario.Usuario;
import Punto2.strategy.NotificacionInmediata;
import Punto2.strategy.NotificacionDiaria;

public class Main {
    public static void main(String[] args) {

        // Crear estrategias
        NotificacionStrategy email = new EmailNotificacion();
        NotificacionStrategy sms = new SMSNotificacion();
        NotificacionStrategy sin = new SinNotificacion();
        TiempoNotificacionStrategy inmediata = new NotificacionInmediata();
        TiempoNotificacionStrategy diaria = new NotificacionDiaria();

        // Crear usuarios con combinaciones distintas
        Usuario maria = new Usuario("María Torres", "maria@gmail.com", email, inmediata);
        Usuario pedro = new Usuario("Pedro Ruiz", "3001223344", sms, diaria);
        Usuario jose = new Usuario("jose ramirez", "3114563244", sin, diaria);

        // Contexto
        GestorNotificaciones gestor = new GestorNotificaciones();

        // Simular eventos
        gestor.enviarTransaccion(maria, 50000);
        gestor.enviarAlertaSaldo(pedro, 4000);
        gestor.enviarPromocion(pedro, "¡Gana cashback del 15%!");
        gestor.enviarPromocion(jose, "¡Gana cashback del 15%!");

        // Cambiar preferencias
        pedro.cambiarTiempo(inmediata);
        gestor.enviarTransaccion(pedro, 25000);
        jose.cambiarCanal(email);
        gestor.enviarAlertaSaldo(jose, 3000);

    }
}