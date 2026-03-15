import java.util.Scanner;

public class AutoPark {
    private final int MAX_ITEMS = 10;
    private String name;
    private double revenue;
    private Item[] items;

    public AutoPark(String name) {
        this.name = name;
        this.revenue = 0.0;
        this.items = new Item[MAX_ITEMS];
    }

    // The get/set methods
    public String getName() { return name; }
    public double getRevenue() { return revenue; }

    public boolean addItem(Item anItem) {
        for (int i = 0; i < MAX_ITEMS; i++) {
            if (items[i] == null) {
                items[i] = anItem;
                return true;
            }
        }
        return false;
    }

    public void displayItems() {
        for (int i = 0; i < MAX_ITEMS; i++) {
            if (items[i] != null) {
                System.out.println(items[i].toString());
            }
        }
    }

    public void sellItems() {
        Scanner scanner = new Scanner(System.in);
        displayItems();

        System.out.print("Enter item index to sell: ");
        int index = scanner.nextInt();

        if (index < 0 || index >= MAX_ITEMS || items[index] == null) {
            System.out.println("Invalid item index!");
            return;
        }

        System.out.print("Enter quantity to sell: ");
        int quantity = scanner.nextInt();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (items[index].getInvQuantity() < quantity) {
            System.out.println("Not enough stock to sell.");
            return;
        }

        sellItems(index, quantity);

        System.out.printf("Sold %d units of %s for $%.2f.%n", quantity, items[index].toString(), items[index].getPrice() * quantity);
    }

    public void sellItems(int index, int amount) {
        if (index < 0 || index >= MAX_ITEMS || items[index] == null || amount <= 0 || items[index].getInvQuantity() < amount) {
            return; // Invalid index or amount, no sale will happen
        }

        double sale = items[index].sellUnits(amount);
        if (sale > 0) {
            revenue += sale;
        }
    }
}