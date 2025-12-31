package mypackage;

public class Horse {
    
    protected String name;
    protected int x;
    protected int y;

    public Horse (String name, int x, int y)
    {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public void move ()
    {
        System.out.println(this.name + " se déplace avec des coordonnées (X = " + this.x + ", Y = " + this.y + ")");
    }

}
