package mypackage;

public class Pegasus extends Horse {
    
    private int z;

    public Pegasus (String name, int x, int y)
    {
        super(name, x, y);
    }

    public void fly (int z)
    {
        this.z = z;
        System.out.println("Il se déplace dans les airs avec la coordonnée (Z = " + this.z + ")");
    }

}
