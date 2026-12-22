package com.itay.itayshairoproj.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    public enum OrderStatus {
        SAVED_LOCALLY,     // נשמר לעצמי (טיוטה / דף 7)
        SENT_TO_WAREHOUSE, // נשלח למחסנאי (הזמנה קיימת / דף 6)
        RETURNED           // הוחזר למחסן
    }

    private String orderId;
    private String userId;
    private String orderedFor; // שם הקבוצה הנבחרת או "פרטי" (על שם המשתמש עצמו)
    private List<OrderItem> items;
    private long date;
    private OrderStatus status;

    // בנאי ריק
    public Order() {
        this.items = new ArrayList<>();
        this.date = System.currentTimeMillis();
        this.status = OrderStatus.SAVED_LOCALLY;
    }

    public Order(String orderId, String userId, String orderedFor, List<OrderItem> items, long date, OrderStatus status) {
        this.orderId = orderId;
        this.userId = userId;
        this.orderedFor = orderedFor;
        this.items = items;
        this.date = date;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getOrderedFor() { return orderedFor; }
    public void setOrderedFor(String orderedFor) { this.orderedFor = orderedFor; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public long getDate() { return date; }
    public void setDate(long date) { this.date = date; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", userId='" + userId + '\'' +
                ", orderedFor='" + orderedFor + '\'' +
                ", items=" + items +
                ", date=" + date +
                ", status=" + status +
                '}';
    }
}
