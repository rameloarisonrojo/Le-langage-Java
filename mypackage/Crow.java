package mypackage;

public class Crow extends LivingThings implements Flyable {
    
    public Crow()
    {
        this.name = "Corbeaux";
    }

    public void eat()
    {
        System.out.println("Les corbeaux mangent du cadavre . ");
    }

    public void sleep()
    {
        System.out.println("Les corbeaux dorment environ 6h par jour . ");
    }

    public void fly()
    {
        System.out.println("Les " + this.name + " se déplacent dans les airs en agitant lentement ses ailes . ");
    }
}
