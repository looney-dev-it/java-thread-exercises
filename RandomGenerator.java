import java.util.Random;

public class RandomGenerator extends Thread{
    private int id;
    private boolean _isRunning = false;

    public RandomGenerator(){
        _isRunning = true;
    }

    private void writeValue() {
        Random random = new Random();
        this.id = random.nextInt(10);
        System.out.println(this.getName() + " - ID : " + this.id);
    }
    public void stopThread() {
        _isRunning = false;
    }

    public void sleep(int ms){
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {}
    }

    @Override
    public void run() {
        while(_isRunning) {
            writeValue();
            sleep(200);
        }
    }
}
