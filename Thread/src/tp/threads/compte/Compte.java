package tp.threads.compte;

public class Compte {

    private int solde = 0;

    public synchronized void ajouter(int s) {

        solde += s;

        System.out.print(" ajoute " + s);
    }

    public synchronized void retirer(int s) {

        solde -= s;

        System.out.print(" retire " + s);
    }

    public synchronized void operationNulle(int s) {

        solde += s;

        System.out.print(" ajoute " + s);

        solde -= s;

        System.out.print(" retire " + s);
    }

    public synchronized int getSolde() {

        return solde;
    }
}
