# Brewtiful Coffee Shop — Decorator Pattern

A Java implementation of the **Decorator Design Pattern** for customizing coffee orders at **Brewtiful**. Customers can start with a base coffee and dynamically wrap it with any combination of toppings or flavor shots to compute the combined description and total cost.

## Project Structure

- **`Coffee.java`** — Component interface declaring `getDescription()` and `getCost()`.
- **`BlackCoffee.java`** — Concrete component representing Black Coffee (`₱ 100.00`).
- **`Espresso.java`** — Concrete component representing Espresso (`₱ 120.00`).
- **`CoffeeDecorator.java`** — Abstract decorator implementing `Coffee`, holding a `private Coffee wrappedCoffee` reference (with constructor and `setWrappedCoffee` setter) and delegating calls to the wrapped object.
- **`Milk.java`** — Concrete decorator adding `", Milk"` (`+ ₱ 25.00`).
- **`CaramelSyrup.java`** — Concrete decorator adding `", Caramel Syrup"` (`+ ₱ 40.00`).
- **`Sugar.java`** — Concrete decorator adding `", Sugar"` (`+ ₱ 10.00`).
- **`WhippedCream.java`** — Concrete decorator adding `", Whipped Cream"` (`+ ₱ 30.00`).
- **`Main.java`** — Driver program demonstrating base orders and stacked decorators.

## How to Compile and Run

```bash
javac *.java
java Main
```

## Sample Output

```text
Order 1: Black Coffee | Cost: ₱ 100.00
Order 2: Black Coffee, Milk, Caramel Syrup | Cost: ₱ 165.00
Order 3: Espresso, Milk, Sugar, Caramel Syrup, Whipped Cream | Cost: ₱ 225.00
```
