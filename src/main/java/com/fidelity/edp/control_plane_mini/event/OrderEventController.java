package com.fidelity.edp.control_plane_mini.event;

import com.fidelity.edp.commerce.OrderCreated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dev")
public class OrderEventController {

    private final OrderEventPublisher publisher;

    public OrderEventController(OrderEventPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping("/publish-event")
    public String publishEvent() {
        // Sample record values straight from Appendix B
        OrderCreated event = OrderCreated.newBuilder()
                .setEventId("6d2c1a90-3f77-4b8e-8a10-9c2b7e4d5f22")
                .setOrderId("ORD-500231")
                .setCustomerId("CUST-8842")
                .setOrderTotal(129.50)
                .setCurrency("USD")
                .setItemCount(3)
                .setStatus("CREATED")
                .setCreatedAt(1767513600000L)
                .setLob("commerce")
                .build();

        publisher.publish(event);
        return "Sent OrderCreated event: " + event.getOrderId();
    }
}
