public class MainDish extends MenuItem {

    private String size;
    private double basePrice;

    public MainDish(int code, String name, double price, String size) {

        super(code, name, price);

        basePrice = price;

        this.size = "S";

        setSize(size);

    }

    public String getSize() {
        return size;
    }

    public boolean setSize(String size) {

        if (size == null) {
            return false;
        }

        if (size.equalsIgnoreCase("S")) {

            this.size = "S";
            setPrice(basePrice);

        } else if (size.equalsIgnoreCase("M")) {

            this.size = "M";
            setPrice(basePrice * 1.3);

        } else if (size.equalsIgnoreCase("L")) {

            this.size = "L";
            setPrice(basePrice * 1.6);

        } else {

            return false;
        }

        return true;
    }

    @Override
    public int getPreparationMinutes() {
        return 20;
    }

    @Override
    public String getCategory() {
        return "Main Dish";
    }

}
