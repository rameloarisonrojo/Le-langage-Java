package mypackage;

abstract public class LivingThings {
    

    protected String name;

    public String whatIsThat ()
    {
        return name;
    }

    abstract public void eat();
    abstract public void sleep();
}
