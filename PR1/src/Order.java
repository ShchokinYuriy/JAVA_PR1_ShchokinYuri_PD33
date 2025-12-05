import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private int id;
    private List<OrderItem> items;
    private LocalDateTime date;
    private double totalPrice;

    public Order(int id, List<OrderItem> items) {
        this.id = id;
        this.items = items;
        this.date = LocalDateTime.now();
        this.totalPrice = calculateTotal();
    }

    private double calculateTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getProduct().getPrice() * item.getQuantity();
        }
        return sum;
    }

    public int getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Замовлення #" + id + " (" + date + ")\n");

        for (OrderItem item : items) {
            sb.append("- ")
                    .append(item.getProduct().getName())
                    .append(" × ")
                    .append(item.getQuantity())
                    .append(" = ")
                    .append(item.getProduct().getPrice() * item.getQuantity())
                    .append(" грн\n");
        }

        sb.append("Загальна сума: ").append(totalPrice).append(" грн");
        return sb.toString();
    }
}
