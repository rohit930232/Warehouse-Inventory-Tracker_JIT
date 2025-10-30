public class Product {
    private int id;
    private String name;
    private int quantity;
    private int thres;

    public Product(int id, String name, int quantity, int threshold) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.thres = threshold;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getThreshold() {
        return thres;
    }

    public void setQuantity(int q) {
        this.quantity = q;
    }
}
