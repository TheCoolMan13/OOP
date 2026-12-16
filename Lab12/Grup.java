public class Grup implements Valoare{
    private Set<Valoare> setValori= new HashSet<>;

    public void adauga(Valoare v)
    {
        setValori.add(v);
    }
    
}