import java.util.*;

public class Warehouse {
    private Map<Integer, Product> item = new HashMap<Integer,Product>();
    private List<StockObserver> ob = new ArrayList<StockObserver>();

    public void addObserver(StockObserver o) {
        ob.add(o);
    }

    public void addProduct(Product p) {
        if (!item.containsKey(p.getId())) {
            item.put(p.getId(), p);
        } else {
            System.out.println("product exist");
        }
    }

    public void receiveShipment(int id, int qty) {
        Product p = item.get(id);
        if (p != null) {
            int newQty = p.getQuantity() + qty;
            p.setQuantity(newQty);
        } else {
            System.out.println("invalid product id");
        }
    }

    public void fulfillOrder(int id, int qty) {
        Product p = item.get(id);
        if (p == null) {
            System.out.println("invalid product id");
            return;
        }
        if (p.getQuantity() < qty) {
            System.out.println("not stock");
            return;
        }
        int newQty = p.getQuantity() - qty;
        p.setQuantity(newQty);
        if (newQty < p.getThreshold()) {
            for (StockObserver o : ob) {
                o.onLowStock(p);
            }
        }
    }

    public void showAll() {
        for (Product p : item.values()) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getQuantity());
        }
    }
}
