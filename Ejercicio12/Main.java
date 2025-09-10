package Ejercicio12;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        RegistroAccesos registro = new RegistroAccesos();

        // Simular accesos concurrentes con múltiples hilos
        Runnable tarea = () -> {
            for (int i = 0; i < 100; i++) {
                registro.registrarAcceso("usuario" + (i % 5)); // usuarios 0..4
            }
        };

        Thread t1 = new Thread(tarea);
        Thread t2 = new Thread(tarea);
        Thread t3 = new Thread(tarea);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        registro.top3Usuarios();
    }
}
