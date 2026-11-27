import java.util.Scanner;

public class RestaurantApp {

    static Scanner input = new Scanner(System.in);

    static Restaurant restaurant = new Restaurant();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       RESTAURANT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Menu Item");
            System.out.println("2. Show Menu");
            System.out.println("3. New Order");
            System.out.println("4. Add Item To Order");
            System.out.println("5. Cancel Order");
            System.out.println("6. Daily Sales Report");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    addMenuItem();
                    break;

                case 2:
                    showMenu();
                    break;

                case 3:
                    newOrder();
                    break;

                case 4:
                    addItemToOrder();
                    break;

                case 5:
                    cancelOrder();
                    break;

                case 6:
                    restaurant.dailySalesReport();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");

            }

        } while (choice != 7);

        input.close();

    }

    public static int readInt() {

        while (true) {

            try {

                return Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {

                System.out.print("Please enter a number: ");

            }

        }

    }
    public static double readDouble() {

        while (true) {

            try {

                double value = Double.parseDouble(input.nextLine());

                if (value > 0) {
                    return value;
                }

                System.out.print("Enter a positive value: ");

            } catch (NumberFormatException e) {

                System.out.print("Please enter a valid price: ");

            }

        }

    }

    public static void addMenuItem() {

        System.out.println("\n1. Main Dish");
        System.out.println("2. Beverage");
        System.out.println("3. Dessert");

        System.out.print("Select item type: ");

        int type = readInt();

        System.out.print("Enter item code: ");
        int code = readInt();

        System.out.print("Enter item name: ");
        String name = input.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Invalid item name!");
            return;
        }

        System.out.print("Enter base price: ");
        double price = readDouble();

        MenuItem item = null;

        if (type == 1) {

            System.out.print("Enter size (S/M/L): ");
            String size = input.nextLine();

            item = new MainDish(code, name, price, size);

            if (!((MainDish) item).getSize().equalsIgnoreCase(size)) {
                System.out.println("Invalid size!");
                return;
            }

        } else if (type == 2) {

            System.out.print("Enter volume in ml: ");
            int volume = readInt();

            item = new Beverage(code, name, price, volume);

            if (volume <= 0) {
                System.out.println("Invalid volume!");
                return;
            }

        } else if (type == 3) {

            System.out.print("Does it contain nuts? (yes/no): ");
            String answer = input.nextLine();

            boolean nuts;

            if (answer.equalsIgnoreCase("yes")) {
                nuts = true;
            } else if (answer.equalsIgnoreCase("no")) {
                nuts = false;
            } else {
                System.out.println("Invalid answer!");
                return;
            }

            item = new Dessert(code, name, price, nuts);

        } else {

            System.out.println("Invalid item type!");
            return;

        }

        if (restaurant.addMenuItem(item)) {

            System.out.println("Menu item added successfully!");

        } else {

            System.out.println("Unable to add menu item. Check code.");

        }

    }
    public static void showMenu() {

        System.out.println("\n========== RESTAURANT MENU ==========");

        if (restaurant.getMenuCount() == 0) {

            System.out.println("Menu is empty.");
            return;

        }

        for (int i = 0; i < restaurant.getMenuCount(); i++) {

            MenuItem item = restaurant.getMenuItem(i);

            System.out.println("\nCode: " + item.getCode());

            System.out.println("Name: " + item.getName());

            System.out.println("Category: " + item.getCategory());

            System.out.println("Price: Rs. " + item.getPrice());

            System.out.println("Preparation: "
                    + item.getPreparationMinutes() + " minutes");

            if (item instanceof Discountable) {

                Discountable d = (Discountable) item;

                System.out.println("Discount: "
                        + (d.getDiscountRate() * 100) + "%");

            } else {

                System.out.println("Discount: No discount");

            }

        }

    }
    public static void newOrder() {

        System.out.print("Enter order ID: ");
        int orderId = readInt();

        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        if (orderId <= 0 || customerName.trim().isEmpty()) {

            System.out.println("Invalid order details!");
            return;

        }

        Order order = new Order(orderId, customerName);

        if (restaurant.placeOrder(order)) {

            System.out.println("Order created successfully!");

        } else {

            System.out.println("Unable to create order.");

        }

    }
    public static void addItemToOrder() {

        System.out.print("Enter order ID: ");
        int orderId = readInt();

        System.out.print("Enter menu item code: ");
        int itemCode = readInt();

        if (restaurant.addItemToOrder(orderId, itemCode)) {

            System.out.println("Item added to order!");

            Order order = restaurant.getOrderById(orderId);

            System.out.println("Current total: Rs. "
                    + order.calculateTotal());

            System.out.println("Preparation time: "
                    + order.getPreparationTime() + " minutes");

        } else {

            System.out.println("Unable to add item.");

        }

    }
    public static void cancelOrder() {

        System.out.print("Enter order ID: ");

        int orderId = readInt();

        if (restaurant.cancelOrder(orderId)) {

            System.out.println("Order cancelled successfully!");

        } else {

            System.out.println("Order not found!");

        }

    }

}