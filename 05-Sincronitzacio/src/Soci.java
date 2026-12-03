import java.util.Random;

public class Soci extends Thread {

    private final Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random rnd = new Random();
    private final int maxAnys = 10;

    public Soci(String nom) {
        super(nom);
        this.compte = Compte.getInstancia();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override 
    public void run() {
        for (int any = 0; any < maxAnys; any++) {
            for (int mes = 0; mes < 12; mes++) {
                if (mes % 2 == 0) {
                    compte.ingresar(aportacio);
                } else {
                    compte.retirar(aportacio);
                }

                try {
                    Thread.sleep(rnd.nextInt(esperaMax)+1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

}
