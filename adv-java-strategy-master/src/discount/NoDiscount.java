package discount;

public class NoDiscount implements DiscountStrategy{
    @Override
    public double getDiscount(double price) {
        return 0;
    }
}
