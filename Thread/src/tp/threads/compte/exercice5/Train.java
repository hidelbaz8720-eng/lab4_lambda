package tp.threads.compte.exercice5;


public class Train extends Thread {

    private final Gare gare;
    private final long delaiArrivee;
    private final long delaiStation;
    private final int places;

    public Train(Gare gare, int places, long arriveeMs, long stationMs) {

        this.gare = gare;
        this.delaiArrivee = arriveeMs;
        this.delaiStation = stationMs;
        this.places = places;
    }

    @Override
    public void run() {

        try {
            // 1. Attendre avant l'arrivee
            Thread.sleep(delaiArrivee);

            // 2. Signaler l'arrivee
            gare.arriveeTrain(places);

            // 3. Temps de stationnement
            Thread.sleep(delaiStation);

            // 4. Signaler le depart
            gare.departTrain();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Train interrompu.");
        }
    }
}

