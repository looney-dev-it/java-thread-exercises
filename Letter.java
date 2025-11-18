public class Letter extends Thread{
    private int charPos;
    private static int currentPos = -1;
    private final String sentence;
    private boolean isRunning = true;
    private static boolean isReverse = false;

    public Letter(String sentence){
        this.sentence = sentence;
    }
    public Letter(String sentence, int pos){
        this.sentence = sentence;
        this.charPos = pos;
    }

    public void stopThread(){
        this.isRunning = false;
    }
    public void reverse() {
        isReverse = !isReverse;
        if(isReverse){
            currentPos = this.sentence.length() - 1;
        } else {
            currentPos = 0;
        }
    }

    public void setInitCurrentPos(){
        currentPos = 0;
    }

    private void printChar() {
        synchronized (this.sentence) {
            if(currentPos == charPos){
                System.out.print(this.sentence.charAt(this.charPos));

                if(isReverse){
                    if (currentPos == 0)
                        System.out.println();
                    currentPos -= 1;
                } else {
                    if (currentPos == this.sentence.length() - 1)
                        System.out.println();
                    currentPos += 1;
                }

                this.sentence.notifyAll();
            }
        }
    }

    public boolean hasFinishedPrinting(){
        if(isReverse){
            return currentPos != -1;
        } else {
            return currentPos != this.sentence.length();
        }
    }


    private void sleep(int millis){
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {}
    }

    @Override
    public void run() {
        while(isRunning){
            printChar();
            sleep(10);
        }
    }
}
