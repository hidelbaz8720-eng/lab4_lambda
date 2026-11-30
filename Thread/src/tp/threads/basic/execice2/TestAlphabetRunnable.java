package tp.threads.basic.execice2;


public class TestAlphabetRunnable {

    public static void main(String[] args) {

        AlphabetRunnable A1 = new AlphabetRunnable();
        AlphabetRunnable A2 = new AlphabetRunnable();

        Thread T1 = new Thread(A1, "Alpha1");
        Thread T2 = new Thread(A2, "Alpha2");

        T1.start();
        T2.start();
    }
}
