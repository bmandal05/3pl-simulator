package com.example.sim.mock;

import com.example.sim.domain.Order;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/shipments")
public class Mock3PLController {

    @PostMapping
    public Order createShipment(@RequestBody Order order) {
        order.setTrackingId("TRACK-" + UUID.randomUUID().toString().substring(0, 8));
        return order;
    }
}
