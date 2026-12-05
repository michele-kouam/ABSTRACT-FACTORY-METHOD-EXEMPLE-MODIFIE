public class FactoryHybride extends AbsctractFactory {
    @Override
    public Automobile ConstruireAutomobile() {
        return new AutomobileHybride();
    }

    @Override
    public Scooter ConstruireScooter() {
        return new ScooterHybride();
    }
}
