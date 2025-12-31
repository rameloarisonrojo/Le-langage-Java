public class Level {
    
    private String name;
    private int level;

    public Level()
    {
        this.name = "";
        this.level = 0;

        System.out.println("Je m'appelle " + this.name + " . Je suis dans le level " + this.level);
    }

    public Level(String name)
    {
        this.name = name;
        this.level = 0;

        System.out.println("Je m'appelle " + this.name + " . Je suis dans le level " + this.level);
    }
    
    public Level(String name, int level)
    {
        this.name = name;
        this.level = level;

        System.out.println("Je m'appelle " + this.name + " . Je suis dans le level " + this.level);
    }

    public void attack()
    {
        System.out.println("Veuillez attaquez s'il vous plaît ! ");
    }
    
    public void jump()
    {
        System.out.println("Veuillez sauter s'il vous plaît ! ");
    }
    
    public void crawl()
    {
        System.out.println("Veuillez ramper s'il vous plaît ! ");
    }

}
