public class Dessert extends MenuItem implements Discountable {

    private boolean containsNuts;

    public Dessert(int code, String name, double price, boolean containsNuts) {

        super(code, name, price);

        this.containsNuts = containsNuts;

    }

    public boolean isContainsNuts() {
        return containsNuts;
    }

    public void setContainsNuts(boolean containsNuts) {
        this.containsNuts = containsNuts;
    }

    @Override
    public double getDiscountRate() {
        return 0.05;
    }

    @Override
    public int getPreparationMinutes() {
        return 5;
    }

    @Override
    public String getCategory() {
        return "Dessert";
    }

}
