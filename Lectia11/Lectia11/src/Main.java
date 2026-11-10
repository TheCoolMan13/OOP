import java.util.Random;

public class Main {
    public static void main(String[] args)
    {
        Furculita furculita1 = new Furculita();
        Furculita furculita2 = new Furculita();
        Furculita furculita3 = new Furculita();
        Furculita furculita4 = new Furculita();
        Furculita furculita5 = new Furculita();

        Filozof filozof1 = new Filozof(furculita5 , furculita1);
        Filozof filozof2 = new Filozof(furculita1 , furculita2);
        Filozof filozof3 = new Filozof(furculita2 , furculita3);
        Filozof filozof4 = new Filozof(furculita3 , furculita4);
        Filozof filozof5 = new Filozof(furculita4 , furculita5);



    }
}
