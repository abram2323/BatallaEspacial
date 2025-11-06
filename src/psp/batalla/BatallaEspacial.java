package psp.batalla;

public class BatallaEspacial {

    public static void main(String[] args) {
        System.out.println(" ¡Comienza la batalla espacial entre los Zorg y los Blip!\n");

        NaveEstelar zorg = new NaveEstelar("Zorg");
        NaveEstelar blip = new NaveEstelar("Blip");

        Thread hiloZorg = new Thread(zorg);
        Thread hiloBlip = new Thread(blip);

        hiloZorg.start();
        hiloBlip.start();

        try {
            hiloZorg.join();
            hiloBlip.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n  Batalla finalizada. Resultados:");
        System.out.println("Zorg avanzó: " + zorg.getPosicion() + " metros.");
        System.out.println("Blip avanzó: " + blip.getPosicion() + " metros.");

        if (zorg.getPosicion() > blip.getPosicion()) {
            System.out.println("\n Esta batalla la ha ganado la civilización Zorg.");
        } else if (blip.getPosicion() > zorg.getPosicion()) {
            System.out.println("\n Esta batalla la ha ganado la civilización Blip.");
        } else {
            System.out.println("\n ¡Empate!");
        }
    }
}
