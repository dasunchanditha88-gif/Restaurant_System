public class Restaurant {

    private MenuItem[] menuItems;
    private Order[] orders;

    private int menuCount;
    private int orderCount;

    public Restaurant() {

        menuItems = new MenuItem[100];
        orders = new Order[100];

        menuCount = 0;
        orderCount = 0;

    }

    public boolean addMenuItem(MenuItem item) {

        if (item == null || item.getCode() <= 0
                || item.getPrice() <= 0) {
            return false;
        }

        if (menuCount >= 100) {
            return false;
        }

        for (int i = 0; i < menuCount; i++) {

            if (menuItems[i].getCode() == item.getCode()) {
                return false;
            }

        }

        menuItems[menuCount] = item;
        menuCount++;

        return true;
    }

    public MenuItem getMenuItemByCode(int code) {

        for (int i = 0; i < menuCount; i++) {

            if (menuItems[i].getCode() == code) {
                return menuItems[i];
            }

        }

        return null;
    }

    public int getMenuCount() {
        return menuCount;
    }

    public MenuItem getMenuItem(int index) {

        if (index >= 0 && index < menuCount) {
            return menuItems[index];
        }

        return null;
    }

    public boolean placeOrder(Order order) {

        if (order == null || orderCount >= 100) {
            return false;
        }

        for (int i = 0; i < orderCount; i++) {

            if (orders[i].getOrderId() == order.getOrderId()) {
                return false;
            }

        }

        orders[orderCount] = order;
        orderCount++;

        return true;
    }

    public Order getOrderById(int orderId) {

        for (int i = 0; i < orderCount; i++) {

            if (orders[i].getOrderId() == orderId) {
                return orders[i];
            }

        }

        return null;
    }

    public boolean addItemToOrder(int orderId, int itemCode) {

        Order order = getOrderById(orderId);

        MenuItem item = getMenuItemByCode(itemCode);

        if (order == null || item == null) {
            return false;
        }

        return order.addItem(item);
    }

    public boolean cancelOrder(int orderId) {

        for (int i = 0; i < orderCount; i++) {

            if (orders[i].getOrderId() == orderId) {

                orders[i] = orders[orderCount - 1];

                orders[orderCount - 1] = null;

                orderCount--;

                return true;
            }

        }

        return false;
    }

    public void dailySalesReport() {

        double totalSales = 0;

        System.out.println("\n===== DAILY SALES REPORT =====");

        if (orderCount == 0) {

            System.out.println("No orders available.");

        }

        for (int i = 0; i < orderCount; i++) {

            System.out.println("Order ID: "
                    + orders[i].getOrderId());

            System.out.println("Customer: "
                    + orders[i].getCustomerName());

            System.out.println("Total: Rs. "
                    + orders[i].calculateTotal());

            totalSales = totalSales
                    + orders[i].calculateTotal();

            System.out.println("--------------------------");

        }

        System.out.println("Total Sales: Rs. " + totalSales);

    }

}
