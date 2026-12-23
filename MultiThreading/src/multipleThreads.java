public class multipleThreads extends Thread {
    public void run(){
        System.out.println("Thread Name: " +
                Thread.currentThread().getName() +
                " | Priority: " + Thread.currentThread().getPriority());

    }

    public static void main(String[] args) {
        multipleThreads t1 = new multipleThreads();
        multipleThreads t2 = new multipleThreads();
        multipleThreads t3 = new multipleThreads();

        t1.setName("thread1");
        t2.setName("thread2");
        t3.setName("thread3");

        t1.setPriority(5);
        t2.setPriority(3);
        t3.setPriority(2);

        t1.start();
        t2.start();
        t3.start();
    }
}
