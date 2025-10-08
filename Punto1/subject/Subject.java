package Punto1.subject;

//interfaz del subject
import Punto1.observer.Observer;

public interface Subject {
    void suscribir(Observer o);

    void desuscribir(Observer o);

    void notificar(String mensaje);
}
