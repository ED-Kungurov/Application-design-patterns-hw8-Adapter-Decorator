public class Milk extends BeverageDecorator{
    public Milk(Beverage beverage) {
        super(beverage);
    }
    @Override
    public String generate() {
        return super.generate() + "+ Milk ";
    }
    @Override
    public int cost() {
        return super.cost() + 120;
    }
}
