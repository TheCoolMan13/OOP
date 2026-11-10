import java.util.Random;

public class Filozof extends Thread{
    private Furculita furculitaStanga;
    private Furculita furculitaDreapta;

    private Random randomTimer = new Random();

    public Filozof(Furculita furculitaStanga , Furculita furculitaDreapta)
    {
        this.furculitaStanga = furculitaStanga;
        this.furculitaDreapta = furculitaDreapta;
    }

    public void gandeste()
    {
        try{
            int waitTime = randomTimer.nextInt(((5)+1)* 100);
            Thread.sleep(waitTime);
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
