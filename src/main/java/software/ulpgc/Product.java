package software.ulpgc;

public class Product {
    final private String name;
    final private Double price;
    private int discount;

    public Product(int discount, Double price, String name) {
        this.discount = discount;
        this.price = price;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public float getDiscountRate() {
        return (float) (price*((double) discount / 100));
    }
}
