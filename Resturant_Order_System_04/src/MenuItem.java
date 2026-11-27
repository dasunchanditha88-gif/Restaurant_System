public abstract class MenuItem {

    private int code;
    private String name;
    private double price;

    public MenuItem(int code, String name, double price) {

        this.code = code;
        this.name = name;
        this.price = price;

    }

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean setName(String name) {

        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
            return true;
        }

        return false;
    }

    public boolean setPrice(double price) {

        if (price > 0) {
            this.price = price;
            return true;
        }

        return false;
    }

    public abstract int getPreparationMinutes();

    public abstract String getCategory();

}
