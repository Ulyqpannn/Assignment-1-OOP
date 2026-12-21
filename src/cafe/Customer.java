package cafe;

public class Customer {
    private String name;
    private int loyaltyPoints;
    private boolean vip;

    public Customer() {
    }

    public Customer(String name, int loyaltyPoints, boolean vip) {
        this.name = name;
        this.loyaltyPoints = loyaltyPoints;
        this.vip = vip;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        if (loyaltyPoints >= 0) {
            this.loyaltyPoints = loyaltyPoints;
        }
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public boolean hasFreeDrink() {
        return loyaltyPoints >= 100;
    }

    public void addPoints(int points) {
        if (points > 0) {
            loyaltyPoints += points;
        }
    }
}