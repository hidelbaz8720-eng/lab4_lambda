package tp.threads.basic.execice2;


public class TestTwoTask {

    public static void main(String[] args) {

        Runnable task1 = new TwoTask("*****");
        Runnable task2 = new TwoTask("-----");

        Thread t1 = new Thread(task1, "T1");
        Thread t2 = new Thread(task2, "T2");

        t1.start();
        t2.start();
    }
}

