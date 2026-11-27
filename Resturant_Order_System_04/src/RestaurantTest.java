public class RestaurantTest {

    public static void main(String[] args) {

        int pass = 0;
        int fail = 0;

        MainDish dish1 = new MainDish(1, "Rice", 1000, "S");

        if (dish1.getPrice() == 1000) {
            System.out.println("PASS - Small size price");
            pass++;
        } else {
            System.out.println("FAIL - Small size price");
            fail++;
        }



        MainDish dish2 = new MainDish(2, "Kottu", 1000, "M");

        if (Math.abs(dish2.getPrice() - 1300) < 0.01) {
            System.out.println("PASS - Medium size price");
            pass++;
        } else {
            System.out.println("FAIL - Medium size price");
            fail++;
        }


        MainDish dish3 = new MainDish(3, "Noodles", 1000, "L");

        if (Math.abs(dish3.getPrice() - 1600) < 0.01) {
            System.out.println("PASS - Large size price");
            pass++;
        } else {
            System.out.println("FAIL - Large size price");
            fail++;
        }

        Beverage drink = new Beverage(4, "Juice", 500, 250);

        if (drink.getDiscountRate() == 0.10) {
            System.out.println("PASS - Beverage discount");
            pass++;
        } else {
            System.out.println("FAIL - Beverage discount");
            fail++;
        }

        Dessert dessert = new Dessert(5, "Ice Cream", 500, false);

        if (dessert.getDiscountRate() == 0.05) {
            System.out.println("PASS - Dessert discount");
            pass++;
        } else {
            System.out.println("FAIL - Dessert discount");
            fail++;
        }



        if (dish1.getPreparationMinutes() == 20) {
            System.out.println("PASS - Main dish preparation");
            pass++;
        } else {
            System.out.println("FAIL - Main dish preparation");
            fail++;
        }


        Order order1 = new Order(101, "Kamal");

        if (order1.addItem(drink)) {
            System.out.println("PASS - Add item to order");
            pass++;
        } else {
            System.out.println("FAIL - Add item to order");
            fail++;
        }

        if (Math.abs(order1.calculateTotal() - 650) < 0.01) {
            System.out.println("PASS - Total calculation");
            pass++;
        } else {
            System.out.println("FAIL - Total calculation");
            fail++;
        }

        order1.addItem(dish1);

        if (order1.getPreparationTime() == 20) {
            System.out.println("PASS - Longest preparation time");
            pass++;
        } else {
            System.out.println("FAIL - Longest preparation time");
            fail++;
        }

        Order order2 = new Order(102, "Nimal");

        boolean added = true;

        for (int i = 0; i < 10; i++) {

            if (!order2.addItem(drink)) {
                added = false;
            }

        }

        if (added && !order2.addItem(drink)) {
            System.out.println("PASS - Maximum 10 items");
            pass++;
        } else {
            System.out.println("FAIL - Maximum 10 items");
            fail++;
        }

        Restaurant restaurant = new Restaurant();

        restaurant.addMenuItem(dish1);

        if (!restaurant.addMenuItem(
                new MainDish(1, "Pizza", 1200, "S"))) {

            System.out.println("PASS - Duplicate item code");
            pass++;

        } else {

            System.out.println("FAIL - Duplicate item code");
            fail++;

        }

        if (!dish1.setPrice(-500)) {
            System.out.println("PASS - Negative price rejected");
            pass++;
        } else {
            System.out.println("FAIL - Negative price rejected");
            fail++;
        }

        if (!dish1.setSize("XL")) {
            System.out.println("PASS - Invalid size rejected");
            pass++;
        } else {
            System.out.println("FAIL - Invalid size rejected");
            fail++;
        }

        Order order3 = new Order(103, "Sunil");

        restaurant.placeOrder(order3);

        if (restaurant.cancelOrder(103)) {
            System.out.println("PASS - Cancel order");
            pass++;
        } else {
            System.out.println("FAIL - Cancel order");
            fail++;
        }


        System.out.println("\n============================");

        System.out.println("TOTAL PASS: " + pass);

        System.out.println("TOTAL FAIL: " + fail);

        System.out.println("============================");

    }

}