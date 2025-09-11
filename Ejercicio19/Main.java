package Ejercicio19;

public class Main {
    public static void main(String[] args) {
        IndiceInvertido indice = new IndiceInvertido();

        // Agregamos palabras en diferentes páginas
        indice.agregar("java", 1);
        indice.agregar("java", 5);
        indice.agregar("java", 2);
        indice.agregar("estructura", 2);
        indice.agregar("estructura", 3);
        indice.agregar("árbol", 7);
        indice.agregar("árbol", 3);

        // Mostrar todo el índice
        indice.mostrarIndice();

        // Consultar páginas específicas
        System.out.println("\n🔍 Consultando palabra 'java': " + indice.consultar("java"));
        System.out.println("🔍 Consultando palabra 'árbol': " + indice.consultar("árbol"));
        System.out.println("🔍 Consultando palabra 'grafo': " + indice.consultar("grafo")); // no existe
    }
}
