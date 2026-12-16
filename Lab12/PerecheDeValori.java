class PerecheDeValori implements Valoare {
    private final Valoare membrul1;
    private final Valoare membrul2;

    public PerecheDeValori(Valoare membrul1, Valoare membrul2) {
        this.membrul1 = membrul1;
        this.membrul2 = membrul2;
    }

    @Override
    public LinkedList<Valoare> contine(long valoare) {
        LinkedList<Valoare> rezultat = new LinkedList<>();

        rezultat.addAll(membrul1.contine(valoare));
        rezultat.addAll(membrul2.contine(valoare));

        return rezultat;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PerecheDeValori)) return false;

        PerecheDeValori other = (PerecheDeValori) obj;

        return membrul1.equals(other.membrul1)
                && membrul2.equals(other.membrul2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(membrul1, membrul2);
    }

    @Override
    public String toString() {
        return "(" + membrul1 + ", " + membrul2 + ")";
    }
}
