
public class Client{
    public static void main(String[] args){
        FactoryElectrique produitFactory1 = new FactoryElectrique();
        FactoryEssence produitFactory2 = new FactoryEssence();
        FactoryHybride produitFactory3 = new FactoryHybride();

        Automobile produitA = null;
        Scooter produitB = null;

        System.out.println("utilisation de la premiere fabrique");
        produitA = produitFactory1.ConstruireAutomobile();
        produitB = produitFactory1.ConstruireScooter();
        produitA.methodAutomobile();
        produitB.methodeScooter();

        System.out.println("utilisation de la seconde fabrique");
        produitA = produitFactory2.ConstruireAutomobile();
        produitB = produitFactory2.ConstruireScooter();
        produitA.methodAutomobile();
        produitB.methodeScooter();

        System.out.println("utilisation de la fabrique hybride");
        produitA = produitFactory3.ConstruireAutomobile();
        produitB = produitFactory3.ConstruireScooter();
        produitA.methodAutomobile();
        produitB.methodeScooter();
    }
}