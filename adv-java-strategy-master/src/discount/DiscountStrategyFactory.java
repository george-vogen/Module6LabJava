package discount;

public class DiscountStrategyFactory {
    public static DiscountStrategy getDiscountStrategy(char discountType){
        switch (discountType) {
            case 'S':
            case 's':
                return new Sale();
            case 'D':
            case 'd':
                return new Discount();
            case 'L':
            case 'l':
                return new Liquidation();
            default:
                return new NoDiscount();
         }
    }
}
