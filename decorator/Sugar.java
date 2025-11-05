public class Sugar extends BeverageDecorator{
    public Sugar(Beverage beverage) {
        super(beverage);
    }
    @Override
    public String generate() {
        return super.generate() + "+ Sugar ";
    }
    @Override
    public int cost() {
        return super.cost() + 110;
    }
}