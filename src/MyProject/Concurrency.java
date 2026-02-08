package MyProject;

public class Concurrency {
    public static void main(String[] args) {

        Runnable obj1 = () -> {
            for (int i = 2; i <= 10; i += 2) {
                System.out.println("Even no" + i);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }


        };
        Runnable obj2 = () -> {
            for (int i = 1; i < 10; i += 2) {
                System.out.println("Odd no" + i);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);
        t1.start();
        t2.start();


    }
}
