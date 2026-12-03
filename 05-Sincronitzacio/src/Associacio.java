import java.util.Locale;

public class Associacio {

    private static final int numSocis = 1000;
    private final Soci[] socis;

    public Associacio() {
        this.socis = new Soci[numSocis];
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci("Soci-"+i);
        }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci s : socis) {
            s.start();
        }
    }

    public void esperaPeriodeSocis() {
        for (Soci s : socis) {
            try {
                s.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void mostraBalancComptes() {
        float saldoFinal = Compte.getInstancia().getSaldo();
        System.out.printf(Locale.forLanguageTag("ca-ES"), "Saldo: %.2f%n", saldoFinal);
    }

    public static void main(String[] args) {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}
