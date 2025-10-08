package Punto1.subject;

import java.util.ArrayList;
import java.util.List;

import Punto1.observer.Observer;
import Punto1.curso.Curso;

public class OfertaCursos implements Subject {
    // subject que maneja la oferta de cursos
    private List<Observer> observadores;
    private List<Curso> cursos;

    public OfertaCursos() {
        observadores = new ArrayList<>();
        cursos = new ArrayList<>();
    }

    public void suscribir(Observer o) {
        observadores.add(o);
    }

    public void desuscribir(Observer o) {
        observadores.remove(o);
    }

    public void notificar(String mensaje) {
        for (Observer o : observadores) {
            o.actualizar(mensaje);
        }
    }

    public void agregarCurso(Curso c) {
        cursos.add(c);
        notificar("Nuevo curso agregado: " + c.getNombre());
    }

    public void eliminarCurso(Curso c) {
        cursos.remove(c);
        notificar("Curso eliminado: " + c.getNombre());
    }

    public void actualizarCurso(Curso c, String nuevaDescripcion) {
        c.setDescripcion(nuevaDescripcion);
        notificar("Curso actualizado: " + c.getNombre());
    }

    public List<Curso> getCursos() {
        return cursos;
    }
}