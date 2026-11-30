package tp.threads.basic;


public class TwoThread extends Thread {

    // Méthode utilitaire pour faire une pause
    static void waitMs(long m) {
        try {
            Thread.sleep(m);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Travail exécuté par chaque thread
    @Override
    public void run() {

        try {

            // Délai initial aléatoire entre 0 et 1000 ms
            long startDelay = (long) (Math.random() * 1000);

            Thread.sleep(startDelay);

            // Compter de 1 à 10
            for (int i = 1; i <= 10; i++) {

                System.out.println(
                    Thread.currentThread().getName() + " : " + i
                );

                // Pause aléatoire entre 0 et 5000 ms
                long pause = (long) (Math.random() * 5000);

                Thread.sleep(pause);
            }

            // Message de fin
            System.out.println(
                "*** " + Thread.currentThread().getName()
                + " a fini de compter jusqu'à 10"
            );

        } catch (InterruptedException e) {

            System.out.println(
                Thread.currentThread().getName() + " a été interrompu."
            );

            Thread.currentThread().interrupt();
        }
    }

    // Méthode principale
    public static void main(String[] args) {

        // Nombre de threads par défaut
        int n = 3;

        // Lire le nombre de threads depuis les arguments
        if (args.length > 0) {

            try {
                n = Integer.parseInt(args[0]);

            } catch (NumberFormatException e) {

                System.out.println(
                    "Paramètre invalide, utilisation de n=3 par défaut."
                );
            }
        }

        // Limiter le nombre de threads entre 1 et 10
        if (n < 1) {
            n = 1;
        }

        if (n > 10) {
            n = 10;
        }

        // Création du tableau de threads
        TwoThread[] threads = new TwoThread[n];

        // Création, nommage et démarrage des threads
        for (int i = 0; i < n; i++) {

            threads[i] = new TwoThread();

            threads[i].setName("Thread " + (i + 1));

            threads[i].start();
        }

        // Attendre la fin de tous les threads
        for (int i = 0; i < n; i++) {

            try {

                threads[i].join();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                System.out.println("Le thread principal a été interrompu.");
                return;
            }
        }

        // Message final
        System.out.println("Tous les threads ont terminé.");
    }
}
