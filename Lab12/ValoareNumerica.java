public class ValoareNumerica implements Valoare{
    private final long valoare;

    public Valoare(long valoare)
    {
        this.valoare = valoare;
    }
    public getValoare()
    {
        return valoare;
    }
    public boolean equals(Object o)
    {
        if(o instanceof ValoareNumerica)
        {
            if(this.valoare = ((ValoareNumerica)o).getValoare())
            {
                return true;
            }
        }
        return false;
    }
    public int hashCode(){
        return Objects.hash(valoare);
    }

    public LinkedList<ValoareNumerica> contine(long valoare) {
    LinkedList<ValoareNumerica> rezultat = new LinkedList<>();
    if (this.valoare == valoare) {
        rezultat.add(this);
     }
    return rezultat;
    }

    public String toString() {
        return String.valueOf(valoare);
    }

}