package tp.threads.basic.execice2;

public class Alphabet {
    public void affiche() {
        for (char a = 'A'; a <= 'Z'; a++) {
            System.out.print(a);
            try {
                Thread.sleep(10); // ms
            } catch (InterruptedException e) {
                // Ignorer pour le moment
            }
        }
        System.out.print("\n");
    }

    public static void main(String[] args) {
        Alphabet A = new Alphabet();
        A.affiche(); // exécution dans le thread principal uniquement
    }
}
