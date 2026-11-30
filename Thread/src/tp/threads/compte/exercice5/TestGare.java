package tp.threads.compte.exercice5;


public class TestGare {

    public static void main(String[] args) {

        // 1. Creer une gare partagee
        Gare gare = new Gare();

        // 2. Creer et lancer 5 passagers
        for (int i = 1; i <= 5; i++) {

            Thread t = new Thread(
                new Passager("Passager-" + i, gare)
            );

            t.start();
        }

        // 3. Creer un train avec 3 places
        Train train = new Train(gare, 3, 3000, 2000);

        // 4. Lancer le train
        train.start();
    }
}

