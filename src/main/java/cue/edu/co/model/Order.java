package cue.edu.co.model;


public class Order {
    private final String id;
    private final String productId;
    private final int quantity;
    private OrderStatus status;

    public enum OrderStatus { CREATED, CONFIRMED, CANCELLED, COMPLETED }

    public Order(String id, String productId, int quantity) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.status = OrderStatus.CREATED;
    }
    public String getId() { return id; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}

