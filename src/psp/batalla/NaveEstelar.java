package psp.batalla;

public class NaveEstelar implements Runnable {

    private String nombreCivilizacion;
    private int posicion = 0;
    private int tirada = 0;
    private static final Object monitor = new Object();
    private static boolean batallaActiva = true;
    private static final int LIMITE_TIRADAS = 200;

    public NaveEstelar(String nombreCivilizacion) {
        this.nombreCivilizacion = nombreCivilizacion;
    }

    @Override
    public void run() {
        while (batallaActiva && tirada < LIMITE_TIRADAS) {
            avanzar();

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        synchronized (monitor) {
            System.out.println("Nave " + nombreCivilizacion + ": Batalla espacial concluida.");
        }
    }

    private void avanzar() {
        synchronized (monitor) {
            tirada++;
            int avance = (int) (Math.random() * 10) + 1;
            posicion += avance;

            System.out.println("Nave " + nombreCivilizacion + ": Tirada " + tirada +
                               " - He avanzado " + posicion + " metros!");

            if (tirada >= LIMITE_TIRADAS) {
                batallaActiva = false;
            }
        }
    }

    public int getPosicion() {
        return posicion;
    }

    public String getCivilizacion() {
        return nombreCivilizacion;
    }
}
