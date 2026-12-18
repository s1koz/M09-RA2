import java.util.Random;

public class Filosof extends Thread {
    private final String nom;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreita;

    private long iniciGana;
    private long fiGana;
    private long gana;

    private final Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreita() {
        return forquillaDreita;
    }

    public void setForquillaDreita(Forquilla forquillaDreita) {
        this.forquillaDreita = forquillaDreita;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreita() {
        forquillaDreita.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreita();
        System.out.println(
            nom + " té forquilles esq(" + forquillaEsquerra.getNum() +
            ") dreta(" + forquillaDreita.getNum() + ")"
        );
    }

    public void dixarForquilles() {
        forquillaDreita.deixar();
        forquillaEsquerra.deixar();
        System.out.println(nom + " deixa les forquilles");
    }

    public long calcularGana() {
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void pensar() {
        resetGana();
        System.out.println(nom + " pensant");
        dormirAleatori();
    }

    public void menjar() {
        agafarForquilles();
        fiGana = System.currentTimeMillis();
        calcularGana();
        System.out.println(nom + " menja amb gana " + gana);

        dormirAleatori();
        System.out.println(nom + " ha acabat de menjar");

        dixarForquilles();
        resetGana();
    }

    private void dormirAleatori() {
        long ms = 1000 + random.nextInt(1001); // Entre 1s i 2s
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void run() {
        resetGana();
        while (!Thread.currentThread().isInterrupted()) {
            menjar();
            pensar();
        }
    }
}