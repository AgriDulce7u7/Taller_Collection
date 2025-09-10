package Ejercicio15;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Comparator compuesto: puntaje DESC, apellido ASC, nombre ASC
        Comparator<Deportista> rankingComparator = Comparator
                .comparingInt(Deportista::getPuntaje).reversed()
                .thenComparing(Deportista::getApellido)
                .thenComparing(Deportista::getNombre);

        TreeSet<Deportista> ranking = new TreeSet<>(rankingComparator);

        // Insertamos varios deportistas (incluyendo empates)
        ranking.add(new Deportista("Juan", "Pérez", 90));
        ranking.add(new Deportista("Ana", "Gómez", 95));
        ranking.add(new Deportista("Luis", "Martínez", 95)); // empate en puntaje
        ranking.add(new Deportista("Carla", "Gómez", 80));
        ranking.add(new Deportista("Pedro", "Álvarez", 95)); // empate en puntaje
        ranking.add(new Deportista("Sofía", "López", 70));
        ranking.add(new Deportista("Andrés", "Pérez", 90)); // empate en apellido/puntaje
        ranking.add(new Deportista("María", "Zapata", 100));
        ranking.add(new Deportista("Ricardo", "Torres", 85));
        ranking.add(new Deportista("Elena", "Martínez", 95)); // empate mismo apellido
        ranking.add(new Deportista("Diego", "Pérez", 60));
        ranking.add(new Deportista("Lucía", "Gómez", 95));

        // Mostrar top 10
        System.out.println("🏆 TOP 10 Deportistas:");
        ranking.stream().limit(10).forEach(System.out::println);
    }
}
