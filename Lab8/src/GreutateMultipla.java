public class GreutateMultipla implements Greutate{
    Greutate greutati[] = new Greutate[100];
    int cnt;

    public void addGreutate(Greutate g)
    {
        greutati[cnt] = g;
        cnt++;
    }

    public int capacitate(){
        int capacitate = 0;
        for(int i = 0 ; i < cnt ; i++)
        {
            capacitate+= greutati[i].capacitate();
        }
        return capacitate;
    }
}