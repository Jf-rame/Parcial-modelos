package Punto2.usuario;

import Punto2.strategy.NotificacionStrategy;
import Punto2.strategy.TiempoNotificacionStrategy;

public class Usuario {

    private String nombre;
    private String contacto;
    private NotificacionStrategy canal;
    private TiempoNotificacionStrategy tiempo;

    public Usuario(String nombre, String contacto,
            NotificacionStrategy canal,
            TiempoNotificacionStrategy tiempo) {
        this.nombre = nombre;
        this.contacto = contacto;
        this.canal = canal;
        this.tiempo = tiempo;
    }

    public void notificar(String mensaje) {
        tiempo.procesarNotificacion(mensaje, contacto);
        canal.enviar(mensaje, contacto);
    }

    public void cambiarCanal(NotificacionStrategy nuevoCanal) {
        this.canal = nuevoCanal;
        System.out.println(nombre + " cambió el canal de notificación.");
    }

    public void cambiarTiempo(TiempoNotificacionStrategy nuevoTiempo) {
        this.tiempo = nuevoTiempo;
        System.out.println(nombre + " cambió la frecuencia de notificación.");
    }

    public String getNombre() {
        return nombre;
    }
}