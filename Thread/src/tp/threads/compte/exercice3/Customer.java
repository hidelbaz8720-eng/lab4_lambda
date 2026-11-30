package tp.threads.compte.exercice3;


public class Customer {

    int amount = 10000;

    synchronized void withdraw(int amount) {

        System.out.println("going to withdraw...");

        while (this.amount < amount) {

            System.out.println(
                "Less balance; waiting for deposit..."
            );

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        this.amount -= amount;

        System.out.println("withdraw completed...");
        System.out.println("Solde actuel : " + this.amount);
    }

    synchronized void deposit(int amount) {

        System.out.println("going to deposit...");

        this.amount += amount;

        System.out.println("deposit completed...");

        System.out.println("Solde actuel : " + this.amount);

        notifyAll();
    }
}

