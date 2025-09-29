public class Main {
    public static void main(String[] args) {
        EggThread egg = new EggThread();
        ChickenThread chicken = new ChickenThread();

        egg.start();
        chicken.start();

        try {
            egg.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (chicken.isAlive()) {
            try {
                chicken.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Сначала появилась курочка");
        } else {
            System.out.println("Сначала появилось яичко");
        }
    }
}
class EggThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Яичко");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class ChickenThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Курочка");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

