public class Tea implements Beverage {
    @Override
    public String generate() {
        return "tea ";
    }
    @Override
    public int cost() {
        return 300;
    }
}
