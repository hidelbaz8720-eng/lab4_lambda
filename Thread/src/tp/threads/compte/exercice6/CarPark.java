package tp.threads.compte.exercice6;


import java.util.Random;

public class CarPark {

    private int capacity;

    public CarPark(int capacity) {
        this.capacity = capacity;
    }

    // Une voiture tente d'entrer
    public synchronized void arrive() {

        System.out.println(Thread.currentThread().getName() + " arrive");

        // Attendre tant que le parking est plein
        while (capacity == 0) {

            System.out.println(Thread.currentThread().getName() + " attend...");

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        // Une place est disponible
        capacity--;

        System.out.println(Thread.currentThread().getName()
                + " entre dans le parking [il reste "
                + capacity + " place(s)]");
    }

    // Une voiture quitte le parking
    public synchronized void depart() {

        System.out.println(Thread.currentThread().getName() + " repart");

        // Liberer une place
        capacity++;

        System.out.println("Une place s'est liberee [il reste "
                + capacity + " place(s)]");

        // Reveiller les voitures en attente
        notifyAll();
    }

    public static void main(String args[]) {

        CarPark carpark = new CarPark(4);
        Random r = new Random();

        for (int i = 0; i < 100; i++) {

            try {
                // Intervalle entre deux creations de voitures
                Thread.sleep(r.nextInt(5) * 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            new Thread(new Cars("voiture" + i, carpark)).start();
        }
    }
}
