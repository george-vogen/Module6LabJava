package discount;

public class Liquidation implements DiscountStrategy {
    @Override
    public double getDiscount(double price) {return price * 0.75;}
}
