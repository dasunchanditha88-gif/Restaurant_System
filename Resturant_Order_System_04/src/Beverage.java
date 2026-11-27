public class Beverage extends MenuItem implements Discountable {

    private int volume;

    public Beverage(int code, String name, double price, int volume) {

        super(code, name, price);

        this.volume = volume;

    }

    public int getVolume() {
        return volume;
    }

    public boolean setVolume(int volume) {

        if (volume > 0) {
            this.volume = volume;
            return true;
        }

        return false;
    }

    @Override
    public double getDiscountRate() {
        return 0.10;
    }

    @Override
    public int getPreparationMinutes() {
        return 3;
    }

    @Override
    public String getCategory() {
        return "Beverage";
    }

}
