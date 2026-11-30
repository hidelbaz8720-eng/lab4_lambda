package tp.threads.compte;


public class Operation extends Thread {

    private final Compte compte;

    public Operation(String nom, Compte c) {
        super(nom);
        compte = c;
    }


@Override
public void run() {

    while (true) {

        int i = (int) (Math.random() * 10000);

        compte.ajouter(i);

        compte.retirer(i);

        int s = compte.getSolde();

        if (s != 0) {

            System.out.println(
                "\n" + getName() + ": **solde=" + s
            );

            System.exit(1);
        }
    }
}

    public static void main(String[] args) {

        Compte c = new Compte();

        // Création de 20 threads
        for (int i = 0; i < 20; i++) {

            new Operation(
                "" + (char) ('A' + i), c
            ).start();
        }
    }
}
