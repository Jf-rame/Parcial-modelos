package Punto2.usuario;

public class GestorNotificaciones {

    public void enviarTransaccion(Usuario usuario, double monto) {
        usuario.notificar("Se ha realizado una transacción por $" + monto);
    }

    public void enviarAlertaSaldo(Usuario usuario, double saldo) {
        if (saldo < 5000) {
            usuario.notificar("Su saldo es bajo: $" + saldo);
        }
    }

    public void enviarPromocion(Usuario usuario, String promo) {
        usuario.notificar("Nueva promoción disponible: " + promo);
    }
}