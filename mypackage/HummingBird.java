package mypackage;

public class HummingBird extends LivingThings implements Flyable {
    
    public HummingBird()
    {
        this.name = "Colibris";
    }

    public void eat()
    {
        System.out.println("Les colibris mangent de la graine . ");
    }

    public void sleep()
    {
        System.out.println("Les colibris dorment envriron 5h par jour . ");
    }

    public void fly()
    {
        System.out.println("Les " + this.name + " se déplacent dans les airs en agitant rapidement ses ailes . ");
    }
}
