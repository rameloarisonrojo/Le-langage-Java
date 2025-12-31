public enum Color {

    RED("Rouge"), GREEN("Vert"), BLUE("Bleu");

    private String color;

    private Color (String color)
    {
        this.color = color;
    }

    public String toString()
    {
        return this.color;
    }

}