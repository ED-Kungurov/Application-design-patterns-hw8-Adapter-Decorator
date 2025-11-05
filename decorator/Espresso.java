public class Espresso implements Beverage {
    @Override
    public String generate() {
        return "espresso ";
    }
    @Override
    public int cost() {
        return 1000;
    }
}
