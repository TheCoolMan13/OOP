public abstract class AvionDeLupta extends Avion{ 
    public AvionDeLupta(String planeID , int totalEnginePower){
    super(planeID , totalEnginePower);
    }

public void launchMissle()
{System.out.println(getPlaneID() + "- Initiating missile launch procedure - Acquiring target - Launching missile - Breaking away - Missile launch complete");}

}