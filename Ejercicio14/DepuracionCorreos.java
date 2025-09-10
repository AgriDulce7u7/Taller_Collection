package Ejercicio14;

import java.util.*;

public class DepuracionCorreos {
    public static void main(String[] args) {
        // Conjunto de correos (sin orden, únicos)
        Set<String> correos = new HashSet<>();
        correos.add("juan@gmail.com");
        correos.add("maria@hotmail.com");
        correos.add("pedro@outlook.com");
        correos.add("ana@vetado.com");
        correos.add("carlos@empresa.com");
        correos.add("sofia@vetado.com");

        System.out.println("📩 Total inicial: " + correos.size());

        // Lista de dominios vetados
        List<String> vetados = Arrays.asList("vetado.com", "hotmail.com");

        // Recorrer con Iterator y depurar
        Iterator<String> it = correos.iterator();
        while (it.hasNext()) {
            String correo = it.next();
            String dominio = correo.substring(correo.indexOf("@") + 1);

            if (vetados.contains(dominio)) {
                System.out.println("⛔ Eliminando: " + correo);
                it.remove(); // eliminación segura
            }
        }

        System.out.println("✅ Total final: " + correos.size());
        System.out.println("Correos depurados: " + correos);
    }
}

