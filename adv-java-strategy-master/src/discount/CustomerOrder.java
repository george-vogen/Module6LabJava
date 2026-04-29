package discount;

public class CustomerOrder {

    private String customerName;
    private double billAmount;
    private char discountType;
    DiscountStrategy discountStrategy;

    public CustomerOrder(String customerName, double billAmount, char discountType) {
        this.customerName = customerName;
        this.billAmount = billAmount;
        this.discountType = discountType;
        discountStrategy = DiscountStrategyFactory.getDiscountStrategy(discountType);
    }

    public double getBillAmount() {
        return billAmount - discountStrategy.getDiscount(billAmount);
    }


    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "Customer{"
                + "customerName='" + customerName + '\''
                + ", billAmount=" + billAmount
                + ", discountType=" + discountType
                + '}';
    }
}
