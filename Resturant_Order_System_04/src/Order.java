public class Order {

    private int orderId;
    private String customerName;

    private MenuItem[] items;
    private int itemCount;

    public Order(int orderId, String customerName) {

        this.orderId = orderId;
        this.customerName = customerName;

        items = new MenuItem[10];
        itemCount = 0;

    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getItemCount() {
        return itemCount;
    }

    public MenuItem getItem(int index) {

        if (index >= 0 && index < itemCount) {
            return items[index];
        }

        return null;
    }

    public boolean addItem(MenuItem item) {

        if (item == null || itemCount >= 10) {
            return false;
        }

        items[itemCount] = item;
        itemCount++;

        return true;
    }

    public double calculateTotal() {

        double total = 0;

        for (int i = 0; i < itemCount; i++) {

            double itemPrice = items[i].getPrice();

            if (items[i] instanceof Discountable) {

                Discountable discountItem =
                        (Discountable) items[i];

                double discount = discountItem.getDiscountRate();

                itemPrice = itemPrice - (itemPrice * discount);

            }

            total = total + itemPrice;

        }


        if (total < 2000) {
            total = total + 200;
        }

        return total;
    }

    public int getPreparationTime() {

        int longestTime = 0;

        for (int i = 0; i < itemCount; i++) {

            int time = items[i].getPreparationMinutes();

            if (time > longestTime) {
                longestTime = time;
            }

        }

        return longestTime;
    }

}
