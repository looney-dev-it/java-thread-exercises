//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void Exercise1() {
        // Exercise 1
        System.out.println("Starting exercise 1 ...");
        Thread t1 = new Thread(new SimpleCounter(10));
        Thread t2 = new Thread(new SimpleCounter(5));
        Thread t3 = new Thread(new SimpleCounter(20));

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
        }

        System.out.println("Exercise 1 finished ...");
    }

    static void Exercise2() {
        // Exercise 2
        System.out.println("Starting exercise 2 ...");
        RandomGenerator[] rgS = new RandomGenerator[5];

        for(int i = 0; i < rgS.length; i++){
            rgS[i] = new RandomGenerator();
            rgS[i].start();
        }

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {}

        for(int i = 0; i < rgS.length; i++){
            rgS[i].stopThread();
        }

        System.out.println("Exercise 2 finished ...");
    }

    public static void main(String[] args) {
        Exercise1();
        Exercise2();

        // Exercise 3
        System.out.println("Starting sentence by letters ...");
        String sentence = "Hello I am the sentence";
        Letter[] letters = new Letter[sentence.length()];
        for(int i = 0; i < sentence.length(); i++){
            letters[i] = new Letter(sentence, i);
            letters[i].start();
        }

        letters[0].setInitCurrentPos();

        try{
            while(letters[0].hasFinishedPrinting())
                Thread.sleep(10);
        }catch(InterruptedException e){}

        System.out.println("Reverse order ...");
        letters[0].reverse();

        try{
            while(letters[0].hasFinishedPrinting())
                Thread.sleep(10);
        }catch(InterruptedException e){}

        System.out.println("Finished reversed ... stopping threads ...");
        for(int i = 0; i < sentence.length(); i++){
            letters[i].stopThread();
        }

    }
}