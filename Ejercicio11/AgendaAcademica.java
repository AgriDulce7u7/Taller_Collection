package Ejercicio11;

import java.time.LocalDate;
import java.util.*;

public class AgendaAcademica {
    private TreeMap<LocalDate, List<Actividad>> agenda;

    public AgendaAcademica() {
        this.agenda = new TreeMap<>();
    }

    // Agregar actividad en una fecha
    public void agregarActividad(LocalDate fecha, Actividad actividad) {
        agenda.computeIfAbsent(fecha, k -> new ArrayList<>()).add(actividad);
    }

    // Obtener la fecha más próxima (>= hoy) y sus actividades
    public void actividadMasProxima() {
        LocalDate hoy = LocalDate.now();
        Map.Entry<LocalDate, List<Actividad>> proxima = agenda.ceilingEntry(hoy);

        if (proxima != null) {
            System.out.println("📌 Próxima actividad (" + proxima.getKey() + "):");
            proxima.getValue().forEach(a -> System.out.println(" - " + a));
        } else {
            System.out.println("✅ No hay actividades próximas.");
        }
    }

    // Generar reporte entre dos fechas [inicio, fin]
    public void reporteEntre(LocalDate inicio, LocalDate fin) {
        SortedMap<LocalDate, List<Actividad>> subMapa = agenda.subMap(inicio, true, fin, true);

        if (subMapa.isEmpty()) {
            System.out.println("⚠️ No hay actividades entre " + inicio + " y " + fin);
            return;
        }

        System.out.println("📅 Reporte de actividades entre " + inicio + " y " + fin + ":");
        for (Map.Entry<LocalDate, List<Actividad>> entry : subMapa.entrySet()) {
            System.out.println(entry.getKey() + ":");
            entry.getValue().forEach(a -> System.out.println(" - " + a));
        }
    }
}
