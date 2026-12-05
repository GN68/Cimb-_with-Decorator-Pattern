public class Main {
    public static void main(String[] args) {
        Coffee order1 = new BlackCoffee();
        printOrder("Order 1", order1);

        Coffee order2 = new CaramelSyrup(new Milk(new BlackCoffee()));
        printOrder("Order 2", order2);

        Coffee order3 = new WhippedCream(new CaramelSyrup(new Sugar(new Milk(new Espresso()))));
        printOrder("Order 3", order3);
    }

    private static void printOrder(String label, Coffee coffee) {
        System.out.printf("%s: %s | Cost: ₱ %.2f%n", label, coffee.getDescription(), coffee.getCost());
    }
}
