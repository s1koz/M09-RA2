public class Taula {

    private final Filosof[] comensals;
    private final Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        this.comensals = new Filosof[numFilosofs];
        this.forquilles = new Forquilla[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
            comensals[i] = new Filosof("fil" + i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            Forquilla esq = forquilles[i];
            Forquilla dret = forquilles[(i + 1) % numFilosofs];
            comensals[i].setForquillaEsquerra(esq);
            comensals[i].setForquillaDreta(dret);
        }
    }

    public void showTaula() {
        for (Filosof f : comensals) {
            System.out.println("Comensal:" + f.getName()
                    + " esq:" + f.getForquillaEsquerra().getNumero()
                    + " dret:" + f.getForquillaDreta().getNumero());
        }
        System.out.println("--------------------------------");
    }

    public void cridarATaula() {
        for (Filosof f : comensals) {
            f.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }
}