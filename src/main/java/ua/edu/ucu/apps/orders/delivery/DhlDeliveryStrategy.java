package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by DHL. The tracking note starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "DHL: express parcel with " + items.size() + " item(s) picked up by a courier";
    }
}
