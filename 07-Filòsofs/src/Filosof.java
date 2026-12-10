import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private final Random rnd = new Random();

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    public void setGana(int gana) {
        this.gana = gana;
    }

    public void menjar() {
        System.out.println("Filòsof: " + getName() + " menja");
        dormirEntre(1000, 2000);
        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
        gana = 0;
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        dormirEntre(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            boolean haMenjat = false;

            while (!haMenjat) {
                if (forquillaEsquerra != null && !forquillaEsquerra.isEnUs()) {
                    forquillaEsquerra.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                    if (forquillaDreta != null && !forquillaDreta.isEnUs()) {
                        forquillaDreta.setEnUs(true);
                        System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());

                        menjar();

                        forquillaDreta.setEnUs(false);
                        forquillaEsquerra.setEnUs(false);
                        haMenjat = true;
                    } else {
                        forquillaEsquerra.setEnUs(false);
                        System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                        gana++;
                        System.out.println("Filòsof: " + getName() + " gana=" + gana);
                        dormirEntre(500, 1000);
                    }
                } else {
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    dormirEntre(500, 1000);
                }
            }

            pensar();
        }
    }

    private void dormirEntre(int minMs, int maxMs) {
        int espera = rnd.nextInt(maxMs - minMs + 1) + minMs;
        try {
            Thread.sleep(espera);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}