import java.util.Random;

public class Filosof extends Thread {

    private final int numero;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private final Random random = new Random();

    public Filosof(int numero) {
        super("Fil" + numero);
        this.numero = numero;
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

    public void menjar() throws InterruptedException {
        System.out.println(getName() + " menja");
        Thread.sleep(tempsAleatori(1000, 2000));
        gana = 0;
        System.out.println(getName() + " ha acabat de menjar");
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        Thread.sleep(tempsAleatori(1000, 2000));
    }

    // No torna fins que el filòsof té les dues forquilles
    public void agafarForquilles() throws InterruptedException {
        while (true) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");

            if (!agafarForquillaEsquerra()) {
                gana++;
                esperarForquilla(forquillaEsquerra);
            } else if (!agafarForquillaDreta()) {
                gana++;
                // Deixa l'esquerra abans d'esperar per evitar l'interbloqueig
                deixarForquilla(forquillaEsquerra);
                esperarForquilla(forquillaDreta);
            } else {
                System.out.println(getName() + " té forquilles esq("
                        + forquillaEsquerra.getNumero() + ") dreta("
                        + forquillaDreta.getNumero() + ") i gana:" + gana);
                return;
            }
        }
    }

    public boolean agafarForquillaEsquerra() {
        return agafarForquilla(forquillaEsquerra, "esq");
    }

    public boolean agafarForquillaDreta() {
        return agafarForquilla(forquillaDreta, "dreta");
    }

    public void deixarForquilles() {
        deixarForquilla(forquillaEsquerra);
        deixarForquilla(forquillaDreta);
    }

    private boolean agafarForquilla(Forquilla forquilla, String costat) {
        synchronized (forquilla) {
            if (forquilla.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla " + costat
                        + " en mans de:" + forquilla.getPropietari());
                return false;
            }
            forquilla.setPropietari(numero);
            return true;
        }
    }

    // Espera entre 0,5s i 1s, o menys si qui té la forquilla fa notifyAll
    private void esperarForquilla(Forquilla forquilla) throws InterruptedException {
        synchronized (forquilla) {
            if (forquilla.getPropietari() != Forquilla.LLIURE) {
                forquilla.wait(tempsAleatori(500, 1000));
            }
        }
    }

    private void deixarForquilla(Forquilla forquilla) {
        synchronized (forquilla) {
            forquilla.setPropietari(Forquilla.LLIURE);
            forquilla.notifyAll();
        }
    }

    private int tempsAleatori(int minim, int maxim) {
        return minim + random.nextInt(maxim - minim + 1);
    }

    @Override
    public void run() {
        try {
            while (true) {
                agafarForquilles();
                menjar();
                deixarForquilles();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}