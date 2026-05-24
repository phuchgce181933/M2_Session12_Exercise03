public abstract class Drink implements IPromotion {

    // Encapsulation
    private String id;
    private String name;
    private double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Abstract method
    public abstract void prepare();

    // Display info
    public void displayInfo() {

        System.out.println("ID: " + id);
        System.out.println("Tên món: " + name);
        System.out.println("Giá: " + price);

        prepare();
    }

    // Promotion
    @Override
    public void applyDiscount(double percentage) {

        double discount = price * percentage / 100;

        price = price - discount;
    }

    // Getter & Setter
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}