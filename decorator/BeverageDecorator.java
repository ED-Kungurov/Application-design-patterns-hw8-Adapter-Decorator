public abstract class BeverageDecorator implements Beverage {
    private Beverage beverage;
    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
    @Override
    public String generate() {
        return beverage.generate();
    }
    @Override
    public int cost() {
        return beverage.cost();
    }
}
