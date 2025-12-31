public class Cat {

    private String name;
    private int age;

    public Cat(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public void presentation() {
        System.out.println("Mon chat s'appelle " + this.name + " . Il a " + this.age + " ans . ");
    }
}
