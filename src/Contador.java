public class Contador {

    private int valor = 0;

    public void incrementarSinSincronizar() {
        valor++;
    }

    public synchronized void incrementarSincronizado() {
        valor++;
    }

    public void incrementarConBloque() {
        synchronized (this) {
            valor++;
        }
    }

    public int getValor() {
        return valor;
    }
}
