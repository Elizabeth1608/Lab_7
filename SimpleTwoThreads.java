public class SimpleTwoThreads {
    
   static class EvenThread extends Thread {
        @Override
        public void run() {
            for (int i = 2; i <= 10; i += 2) {
                System.out.println("EvenThread: " + i);
            }
        }
    }

    public static void main(String[] args) {
        EvenThread evenThread = new EvenThread();
        
        Runnable oddTask = () -> {
            for (int i = 1; i <= 9; i += 2) {
                System.out.println("OddThread: " + i);
            }
        };
        Thread oddThread = new Thread(oddTask);

        evenThread.start();
        oddThread.start();
    }
}
