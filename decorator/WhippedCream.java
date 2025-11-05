public class WhippedCream extends BeverageDecorator{
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }
    @Override
    public String generate() {
        return super.generate() + "+ WhippedCream ";
    }
    @Override
    public int cost() {
        return super.cost() + 130;
    }
}