public class TareaLarga extends Thread {

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Tarea larga trabajando... paso " + i);
                Thread.sleep(1000);
            }

            System.out.println("Tarea larga finalizada");

        } catch (InterruptedException e) {
            System.out.println("Tarea larga interrumpida mientras estaba en espera");
        }
    }
}
