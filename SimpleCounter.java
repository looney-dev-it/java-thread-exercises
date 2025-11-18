public class SimpleCounter implements Runnable {
    private int counter = 0;
    private static int instances = 0;

    public SimpleCounter(int counter) {
        this.counter = counter;
        instances++;
    }

    public void printIt(int value){
        System.out.println("Thread number " + instances + ": " + value);
    }

    public void sleep(int ms){
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {}
    }

    @Override
    public void run() {
        for(int i=this.counter;i>0;i--){
            printIt(i);
            sleep(500);
        }

    }
}
