package cafe;

public class Drink {
    private static int totalDrinks = 0;

    private String name;
    private double price;
    private int volumeMl;
    private boolean hot;

    public Drink() {
        totalDrinks++;
    }

    public Drink(String name, double price, int volumeMl, boolean hot) {
        this.name = name;
        setPrice(price);
        this.volumeMl = volumeMl;
        this.hot = hot;
        totalDrinks++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(int volumeMl) {
        this.volumeMl = volumeMl;
    }

    public boolean isHot() {
        return hot;
    }

    public void setHot(boolean hot) {
        this.hot = hot;
    }

    public static int getTotalDrinks() {
        return totalDrinks;
    }

    public double priceWithTax(double taxRate) {
        return price * (1 + taxRate);
    }

    public void applyDiscount(double percent) {
        if (percent > 0 && percent < 100) {
            price = price - (price * percent / 100.0);
        }
    }
}