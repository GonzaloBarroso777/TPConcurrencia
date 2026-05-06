public class Main {

    public static void main(String[] args) {

        System.out.println("EJERCICIO 1.1 - Extendiendo Thread");

        TareaHilo hilo1 = new TareaHilo("Hilo 1");
        TareaHilo hilo2 = new TareaHilo("Hilo 2");
        TareaHilo hilo3 = new TareaHilo("Hilo 3");

        hilo1.start();
        hilo2.start();
        hilo3.start();

        esperar(hilo1);
        esperar(hilo2);
        esperar(hilo3);


        System.out.println("\nEJERCICIO 1.2 - Implementando Runnable");

        TareaRunnable tarea = new TareaRunnable();

        Thread runnable1 = new Thread(tarea, "Runnable 1");
        Thread runnable2 = new Thread(tarea, "Runnable 2");

        runnable1.start();
        runnable2.start();

        esperar(runnable1);
        esperar(runnable2);


        System.out.println("\nEJERCICIO 2.1 - Condicion de carrera");

        Contador contadorSinControl = new Contador();

        Thread c1 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                contadorSinControl.incrementarSinSincronizar();
            }
        });

        Thread c2 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                contadorSinControl.incrementarSinSincronizar();
            }
        });

        c1.start();
        c2.start();

        esperar(c1);
        esperar(c2);

        System.out.println("Resultado esperado: 200000");
        System.out.println("Resultado obtenido sin sincronizar: " + contadorSinControl.getValor());


        System.out.println("\nEJERCICIO 3.1 - Metodo synchronized");

        Contador contadorSincronizado = new Contador();

        Thread s1 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                contadorSincronizado.incrementarSincronizado();
            }
        });

        Thread s2 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                contadorSincronizado.incrementarSincronizado();
            }
        });

        s1.start();
        s2.start();

        esperar(s1);
        esperar(s2);

        System.out.println("Resultado esperado: 200000");
        System.out.println("Resultado obtenido sincronizado: " + contadorSincronizado.getValor());


        System.out.println("\nEJERCICIO 3.2 - Bloque synchronized");

        Contador contadorConBloque = new Contador();

        Thread b1 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                contadorConBloque.incrementarConBloque();
            }
        });

        Thread b2 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                contadorConBloque.incrementarConBloque();
            }
        });

        b1.start();
        b2.start();

        esperar(b1);
        esperar(b2);

        System.out.println("Resultado esperado: 200000");
        System.out.println("Resultado obtenido con bloque synchronized: " + contadorConBloque.getValor());


        System.out.println("\nEJERCICIO 4.1 - Identidad y prioridades");

        Thread prioridadBaja = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                Thread actual = Thread.currentThread();
                System.out.println("Nombre: " + actual.getName()
                        + " | Prioridad: " + actual.getPriority()
                        + " | Paso: " + i);
            }
        }, "Hilo prioridad baja");

        Thread prioridadAlta = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                Thread actual = Thread.currentThread();
                System.out.println("Nombre: " + actual.getName()
                        + " | Prioridad: " + actual.getPriority()
                        + " | Paso: " + i);
            }
        }, "Hilo prioridad alta");

        prioridadBaja.setPriority(1);
        prioridadAlta.setPriority(10);

        prioridadBaja.start();
        prioridadAlta.start();

        esperar(prioridadBaja);
        esperar(prioridadAlta);


        System.out.println("\nEJERCICIO 4.2 - join e interrupt");

        TareaLarga tareaLarga = new TareaLarga();
        tareaLarga.start();

        try {
            Thread.sleep(3000);
            tareaLarga.interrupt();
            tareaLarga.join();
            System.out.println("El hilo principal continua despues de join");
        } catch (InterruptedException e) {
            System.out.println("El hilo principal fue interrumpido");
        }

        System.out.println("\nFIN DEL PROGRAMA");
    }

    public static void esperar(Thread hilo) {
        try {
            hilo.join();
        } catch (InterruptedException e) {
            System.out.println("El hilo principal fue interrumpido esperando a " + hilo.getName());
        }
    }
}
