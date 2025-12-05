import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<OrderItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addProduct(Product product, int quantity) {
        if (product != null && quantity > 0) {
            for (OrderItem item : items) {
                if (item.getProduct().getId() == product.getId()) {
                    int newQuantity = item.getQuantity() + quantity;
                    items.remove(item);
                    items.add(new OrderItem(product, newQuantity));
                    return;
                }
            }
            items.add(new OrderItem(product, quantity));
        }
    }

    public void removeProduct(int productId) {
        items.removeIf(i -> i.getProduct().getId() == productId);
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public void clear() {
        items.clear();
    }

    public Order checkout(int orderId) {
        if (items.isEmpty()) {
            return null;
        }
        Order order = new Order(orderId, new ArrayList<>(items));
        clear();
        return order;
    }

    @Override
    public String toString() {
        if (items.isEmpty()) {
            return "Кошик порожній";
        }

        StringBuilder sb = new StringBuilder("Кошик:\n");
        double total = 0;
        for (OrderItem item : items) {
            double sum = item.getProduct().getPrice() * item.getQuantity();
            sb.append("- ")
                    .append(item.getProduct().getName())
                    .append(" × ")
                    .append(item.getQuantity())
                    .append(" = ")
                    .append(sum)
                    .append(" грн\n");
            total += sum;
        }
        sb.append("Загальна сума: ").append(total).append(" грн");
        return sb.toString();
    }
}
