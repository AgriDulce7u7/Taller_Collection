package Ejercicio11;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        AgendaAcademica agenda = new AgendaAcademica();

        // Agregar actividades
        agenda.agregarActividad(LocalDate.of(2025, 9, 12), new Actividad("Examen Cálculo", "Capítulo 5 - Integrales"));
        agenda.agregarActividad(LocalDate.of(2025, 9, 15), new Actividad("Entrega Proyecto", "Chat distribuido en Elixir"));
        agenda.agregarActividad(LocalDate.of(2025, 9, 18), new Actividad("Exposición", "Tema: Arquitectura MVC"));
        agenda.agregarActividad(LocalDate.of(2025, 9, 15), new Actividad("Taller", "Ejercicios de JavaFX"));

        // Mostrar la próxima actividad
        agenda.actividadMasProxima();

        // Generar reporte entre dos fechas
        System.out.println();
        agenda.reporteEntre(LocalDate.of(2025, 9, 10), LocalDate.of(2025, 9, 16));
    }
}
