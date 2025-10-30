public class Main {
    public static void main(String[] args) {
        Warehouse w = new Warehouse();

        w.addObserver(new StockObserver() {
            public void onLowStock(Product p) {
                System.out.println("stock low " + p.getName() + " :" + p.getQuantity() + "left");
            }
        });

        Product p1 = new Product(1, "laptop", 0, 5);
        w.addProduct(p1);

        w.receiveShipment(1, 10);
        w.fulfillOrder(1, 6);

        w.showAll();
    }
}

