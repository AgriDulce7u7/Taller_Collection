package Ejercicio18;

public class Main {
    public static void main(String[] args) {
        ListaReproduccion lista = new ListaReproduccion();
        // ejemplo
        lista.agregarCancion(new Cancion("Imagine", "John Lennon"));
        lista.agregarCancion(new Cancion("Billie Jean", "Michael Jackson"));
        lista.agregarCancion(new Cancion("Bohemian Rhapsody", "Queen"));
        lista.agregarCancion(new Cancion("Shape of You", "Ed Sheeran"));

        lista.mostrarLista();

        System.out.println("\n▶ Avanzando...");
        lista.siguiente();
        lista.mostrarLista();

        System.out.println("\n⏪ Retrocediendo...");
        lista.anterior();
        lista.mostrarLista();

        System.out.println("\n🔀 Moviendo canción (posición 3 → posición 1)...");
        lista.mover(3, 1);
        lista.mostrarLista();
    }
}
