package Punto1.main;

import Punto1.curso.Curso;
import Punto1.observer.CommunityManager;
import Punto1.observer.Periodista;
import Punto1.observer.WebMaster;
import Punto1.subject.OfertaCursos;
import Punto1.observer.Observer;

public class Main {
    public static void main(String[] args) {
        // Crear la oferta de cursos (subject)
        OfertaCursos oferta = new OfertaCursos();
        // Crear observadores
        Observer andrea = new WebMaster("Andrea Mahecha");
        Observer luz = new Periodista("Luz Dary Varela");
        Observer laura = new CommunityManager("Laura Molano");
        // Suscribir observadores a la oferta de cursos
        oferta.suscribir(andrea);
        oferta.suscribir(luz);
        oferta.suscribir(laura);
        // Agregar, actualizar y eliminar cursos
        Curso curso1 = new Curso("Inteligencia Artificial aplicada a la educación",
                "Aprende a integrar IA en entornos educativos");
        Curso curso2 = new Curso("Pedagogía decolonial",
                "Reflexiona sobre prácticas educativas inclusivas");

        oferta.agregarCurso(curso1);
        oferta.agregarCurso(curso2);

        oferta.actualizarCurso(curso1, "Curso actualizado con nuevos módulos prácticos");

        oferta.eliminarCurso(curso2);
    }
}