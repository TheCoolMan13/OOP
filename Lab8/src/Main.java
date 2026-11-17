public class Main{
    public static void main(String [] args)
    {
        GreutateSimpla g1 = new GreutateSimpla(10);
        GreutateSimpla g2 = new GreutateSimpla(12);
        System.out.println(g1.capacitate());
        System.out.println(g2.capacitate());

        GreutateDubla g3 = new GreutateDubla(g1 , g2);
        System.out.println(g3.capacitate());

        GreutateMultipla g4 = new GreutateMultipla();
        g4.addGreutate(g1);
        g4.addGreutate(g2);
        g4.addGreutate(g3);
        System.out.println(g4.capacitate());

    }
}