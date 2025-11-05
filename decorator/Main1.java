public class Main1 {
    public static void main(String[] args) {
        Beverage drink = new Espresso();
        drink = new Milk(drink);
        drink = new Sugar(drink);
        System.out.println(drink.cost());
        System.out.println(drink.generate() + "\n");
        drink = new WhippedCream(drink);
        System.out.println(drink.cost());
        System.out.println(drink.generate() + "\n");
        Beverage drink2 = new Tea();
        drink2 = new Milk(drink2);
        System.out.println(drink2.cost());
        System.out.println(drink2.generate());
    }
}
