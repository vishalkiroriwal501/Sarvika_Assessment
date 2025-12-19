import java.util.ArrayList;
import java.util.Scanner;

class item {

    String name;
    double price;

    item(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Ecommerce {

    ArrayList<item> items = new ArrayList<>();

    void addItem(String name, double price) {
        item newItem = new item(name, price);
        items.add(newItem);
        System.out.println("Item add: " + name);
    }

    void displayCart() {
        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }
        for (item it : items) {
            System.out.println("Item: " + it.name + ", Price: $" + it.price);
        }
    }

    void calculate() {
        double total = 0;
        for (item it : items) {
            total += it.price;
        }
        System.out.println("Total Price: $" + total);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ecommerce ecommerce = new Ecommerce();
        int option;

        do {
            System.out.println("\nE-commerce System");
            System.out.println("1. Add Item");
            System.out.println("2. Display Cart");
            System.out.println("3. Calculate cart item");
            System.out.println("0. Exit");
            System.out.print("select one option: ");

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1 -> {
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter item price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    ecommerce.addItem(name, price);
                }

                case 2 -> {
                    ecommerce.displayCart();
                }

                case 3 -> {
                    ecommerce.calculate();
                }

                case 0 -> {
                    System.out.println("Exiting application");
                    System.exit(0);
                }

                default -> {
                    System.out.println("Invalid option");
                }
            }

        } while (true);
    }
}
