package discount;

public class Sale implements DiscountStrategy {
    @Override
    public double getDiscount(double price) {return price * 0.1;}
}
