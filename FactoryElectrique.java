public class FactoryElectrique extends AbsctractFactory {
    public Automobile ConstruireAutomobile(){
        return new AutomobileElectrique();
    }
     public Scooter ConstruireScooter(){
        return new ScooterElectrique();
}
}