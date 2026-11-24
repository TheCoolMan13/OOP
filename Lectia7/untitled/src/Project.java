public abstract class Project implements Risky{
    private Programmer manager;
    private int SIZE = 100
    private Programmer members[] = new Programmer[SIZE];
    private int memberCount;
    private String title;
    private String objective;
    private long fund;

    // public Project(String title, String objective, int managerAge , String managerName , long fund)
    // {
    //     this.title = title;
    //     this.objective = objective;
    //     manager.setAge(managerAge);
    //     manager.setName(managerName);
    //     this.fund = fund;
    // }
    public Project(String title, String objective, Programmer p, long fund)
    {
        this.title = title;
        this.objective = objective;
        this.manager = p;
        this.fund = fund;
    }

    public String toString()
    { return "Name:"+title + " Objective "+ objective;}

    public void addMember(Programmer p)
    {
        if(memberCount < SIZE)
        {members[memberCount++] = p;}
        else
        {  
            private Programmer membersNew[] = new Programmer[SIZE*2];
            for(int i = 0 ; i < SIZE ; i++)
            {
                membersNew[i] = members[i];
            }
            SIZE = SIZE * 2;
            members = membersNew;


            members[memberCount++] = p;
        }
    }
    public int getMemberCount()
    {return memberCount;}

    public double getFund()
    {return fund;}
}
