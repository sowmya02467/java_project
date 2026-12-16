class MyThread extends Thread {

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Child Thread: " + i);
        }
    }
}

public class ThreadExample {

    public static void main(String[] args) {

        MyThread t = new MyThread();

        t.start();

        for (int i = 1; i <= 5; i++) {

            System.out.println("Main Thread: " + i);
        }
    }
}