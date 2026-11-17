public class GreutateDubla implements Greutate{
    Greutate g1;
    Greutate g2;

    public GreutateDubla(Greutate g1 , Greutate g2)
    {
        this.g1 = g1;
        this.g2 = g2;
    }
    
    public int capacitate()
    {
        return g1.capacitate() + g2.capacitate();
    }
}