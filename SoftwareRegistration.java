public class SoftwareRegistration {
    
    private int expirationYear;
    private static int numberOfRegistrations = 5;

    public SoftwareRegistration (int expirationYear)
    {
        if (numberOfRegistrations > 0) {
            this.expirationYear = expirationYear;
            numberOfRegistrations --;
            System.out.println("Logiciel valide : (expiration " + this.expirationYear + " ) ");
            System.out.println("Enregistrements restants : " + numberOfRegistrations);
        } else {
            System.out.println("Maximum de validations effectuées ! ");
        }

        // System.out.println("Enregistrement du produit, valide jusqu'en " + this.expirationYear);
    }

    public int getExpirationYear ()
    {
        return this.expirationYear;
    }
    public void setExpirationYear (int expirationYear)
    {
        this.expirationYear = expirationYear;
    }

    // public void setExpirationYear (int expirationYear)
    // {
    //     this.expirationYear = expirationYear;
    // }

}
