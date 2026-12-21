package cafe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Drink emptyDrink = new Drink();
        System.out.print("Drink name: ");
        emptyDrink.setName(scanner.nextLine());
        System.out.print("Price: ");
        emptyDrink.setPrice(scanner.nextDouble());
        System.out.print("Volume (ml): ");
        emptyDrink.setVolumeMl(scanner.nextInt());
        System.out.print("Is hot (true/false): ");
        emptyDrink.setHot(scanner.nextBoolean());

        System.out.println("Before discount: " + emptyDrink.getPrice());
        emptyDrink.applyDiscount(10);
        System.out.println("After discount: " + emptyDrink.getPrice());
        System.out.println("With 12% tax: " + emptyDrink.priceWithTax(0.12));

        Drink latte = new Drink("Latte", 1500.0, 300, true);
        Drink espresso = new Drink("Espresso", 900.0, 60, true);
        Drink icedTea = new Drink("Iced Tea", 1100.0, 400, false);

        Drink[] drinks = {emptyDrink, latte, espresso, icedTea};
        for (Drink d : drinks) {
            System.out.println(d.getName() + " | " + d.getVolumeMl() + "ml | " + d.getPrice());
        }

        Customer customer = new Customer("Ali", 80, false);
        System.out.println("Free drink before: " + customer.hasFreeDrink());
        customer.addPoints(30);
        System.out.println("Points after: " + customer.getLoyaltyPoints() + ", free drink: " + customer.hasFreeDrink());

        Order order = new Order(customer.getName(), 2, 2400.0, false);
        System.out.println("Avg price: " + order.averageItemPrice() + ", paid before: " + order.isPaid());
        order.markPaid();
        System.out.println("Paid after: " + order.isPaid());

        System.out.println("Total drinks created: " + Drink.getTotalDrinks());
        scanner.close();
    }
}