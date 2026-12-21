package cafe;

public class Order {
    private String customerName;
    private int itemCount;
    private double totalAmount;
    private boolean paid;

    public Order() {
    }

    public Order(String customerName, int itemCount, double totalAmount, boolean paid) {
        this.customerName = customerName;
        this.itemCount = itemCount;
        this.totalAmount = totalAmount;
        this.paid = paid;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        if (totalAmount >= 0) {
            this.totalAmount = totalAmount;
        }
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public double averageItemPrice() {
        if (itemCount == 0) {
            return 0.0;
        }
        return totalAmount / itemCount;
    }

    public void markPaid() {
        paid = true;
    }
}