public class Vegetable {

    private String name;
    public String getName()
    {
        return this.name;
    }

    private Color color;
    public Color getColor()
    {
        return this.color;
    }

    public Vegetable(String name)
    {
        this.name = name;
        this.color = Color.BLUE;
    }

    // public Vegetable(String name, Color color)
    // {
    //     this.name = name;
    //     this.color = Color.GREEN;
    // }

    public String toString()
    {
        return this.name + " est de couleur " + this.color;
    }
}