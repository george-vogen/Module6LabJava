package discount;

public class Discount implements DiscountStrategy {
    @Override
    public double getDiscount(double price) {return price * 0.5;}
}
