public class FactoryEssence extends AbsctractFactory {
    public Automobile ConstruireAutomobile(){
        return new AutomobileEssence();
    }
     public Scooter ConstruireScooter(){
        return new ScooterEssence();
}
}
