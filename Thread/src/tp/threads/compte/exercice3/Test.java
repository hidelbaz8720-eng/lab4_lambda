package tp.threads.compte.exercice3;


public class Test {

    public static void main(String args[]) {

        final Customer c = new Customer();

        // Thread de retrait
        Thread t1 = new Thread() {

            @Override
            public void run() {
                c.withdraw(15000);
            }
        };

        // Thread de dépôt
        Thread t2 = new Thread() {

            @Override
            public void run() {
                c.deposit(10000);
            }
        };

        t1.start();
        t2.start();
    }
}

