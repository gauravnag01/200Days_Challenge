package Day2;

public class EnumOrderStatus {
    enum OrderStatus {
        PENDING,
        PROCESSING,
        SHIPPED,
        DELIVERED,
        CANCELLED
    }
    private static OrderStatus getOrderStatus(
            boolean paymentReceived,
            boolean orderPacked,
            boolean orderShipped,
            boolean orderDelivered,
            boolean orderCancelled
    ) {
        if (orderCancelled) {
            return OrderStatus.CANCELLED;
        }

        if (orderDelivered) {
            return OrderStatus.DELIVERED;
        }

        if (orderShipped) {
            return OrderStatus.SHIPPED;
        }

        if (paymentReceived && orderPacked) {
            return OrderStatus.PROCESSING;
        }

        return OrderStatus.PENDING;
    }

    void main() {
        boolean paymentReceived = true;
        boolean orderPacked = true;
        boolean orderShipped = true;
        boolean orderDelivered = false;
        boolean orderCancelled = false;

        OrderStatus status = getOrderStatus(
                paymentReceived,
                orderPacked,
                orderShipped,
                orderDelivered,
                orderCancelled
        );

        IO.println("Order Status: " + status);
    }
}
